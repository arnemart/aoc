(ns aoc.2026.05.5
  (:require [aoc.common :refer [parse-input]]
            [blancas.kern.core :refer [between space sym* <$> <|> dec-num <*> token* sep-by1 <:>]]
            [clojure.core.match :refer [match]]
            [clojure.math.combinatorics :as combo]
            [clojure.set :refer [union]]
            [clojure.string :as str :refer [includes?]]))

(defn press-button [val button]
  (let [next-val
        (match button
          {:type :append :v v}        (read-string (str (if (zero? val) "" val) v))
          {:type \* :v v}             (* val v)
          {:type \/ :v v}             (quot val v)
          {:type "oct"}               (read-string (Integer/toString val 8))
          {:type "bksp"}              (quot val 10)
          {:type :swap :v1 v1 :v2 v2} (read-string (str/replace (str val) (str v1) (str v2))))]
    (if (> next-val 9999)
      val
      next-val)))

(defn press-many-buttons [buttons]
  (reduce press-button 0 buttons))

(defn next-button [all-buttons {buttons :buttons current :current seen :seen}]
  (->> all-buttons
       (filter #(match %
                  {:type :append}      (< current 1000)
                  {:type \* :v v}      (< (* v current) 9999)
                  {:type \/}           (> current 0)
                  {:type "oct"}        (not= current 0)
                  {:type "bksp"}       (>= current 10)
                  {:type :swap :v1 v1} (includes? (str current) (str v1))))
       (filter #(not (contains? seen (press-button current %))))
       (map (fn [btn]
              (let [val (press-button current btn)]
                {:buttons (concat [btn] buttons)
                 :current val :seen (conj seen val)})))))

(defn next-buttons [all-buttons states]
  (->> states
       (mapcat (partial next-button all-buttons))))

(defn keep-pressing [all-buttons]
  (loop [states [{:buttons [] :current 0 :seen #{0}}] all-seen #{0}]
    (let [next-states (next-buttons all-buttons states)
          next-seen (->> next-states (map :seen) (reduce union))]
      (if (= (count all-seen) (count next-seen))
        (apply + all-seen)
        (recur (->> next-states (map #(assoc % :seen all-seen))) next-seen)))))

(time
 (let [buttons
       (parse-input
        (sep-by1 space
                 (between (sym* \[) (sym* \])
                          (<|> (<$> (fn [[v1 _ v2]] {:type :swap :v1 v1 :v2 v2})
                                    (<:> (<*> dec-num (token* "->") dec-num)))
                               (<$> (fn [[s v]] {:type s :v v})
                                    (<*> (<|> (sym* \*) (sym* \/)) dec-num))
                               (<$> (fn [v] {:type :append :v v})
                                    dec-num)
                               (<$> (fn [v] {:type v})
                                    (<|> (token* "oct") (token* "bksp"))))
                          )))]
   (->> (range 1 4)
        (mapcat #(combo/selections buttons %))
        (map press-many-buttons)
        set
        (apply +)
        (println "Part 1:"))
   
   (->> buttons
        keep-pressing
        (println "Part 2:"))))
