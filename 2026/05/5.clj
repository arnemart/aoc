(ns aoc.2026.05.5
  (:require [aoc.common :refer [parse-input]]
            [blancas.kern.core :refer [between space sym* <$> <|> dec-num <*> token* sep-by1 <:>]]
            [clojure.core.match :refer [match]]
            [clojure.math.combinatorics :as combo]
            [clojure.set :refer [union]]
            [clojure.string :as str]))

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

(defn next-button [buttons seen {current :current}]
  (->> buttons
       (map (partial press-button current))
       (filter #(and (< % 10000) (not (contains? seen %))))
       (map (fn [val]
              {:current val :seen (conj seen val)}))))

(defn keep-pressing [buttons]
  (loop [states [{:current 0}] seen #{0}]
    (let [next-states (->> states
                           (mapcat (partial next-button buttons seen)))
          next-seen (->> next-states
                         (map :seen)
                         (reduce union)
                         (union seen))]
      (if (= (count seen) (count next-seen))
        (apply + seen)
        (recur next-states next-seen)))))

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
                                    (<|> (token* "oct") (token* "bksp")))))))]
   (->> (range 1 4)
        (mapcat #(combo/selections buttons %))
        (map press-many-buttons)
        set
        (apply +)
        (println "Part 1:"))
   
   (->> buttons
        keep-pressing
        (println "Part 2:"))))
