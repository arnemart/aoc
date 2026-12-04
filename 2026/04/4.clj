(ns aoc.2026.04.4
  (:require [aoc.common :refer [parse-input lines zip]]
            [blancas.kern.core :refer [many <|> letter sym*]]))

(defn only-one [pattern]
  (->> pattern set (filter #(not= \? %)) count (>= 1)))

(defn pattern-fits [code len]
  (->> code
       (partition len)
       (apply zip)
       (every? only-one)))

(defn pattern-length [start-at code]
  (if (only-one code)
    1
    (loop [len start-at]
      (if (pattern-fits code len)
        len
        (if (= len (count code))
          ##Inf
          (recur (inc len)))))))

(time
 (let [codes (parse-input (lines (many (<|> letter (sym* \?)))))]
   (->> codes
        (map (partial pattern-length 1))
        (apply +)
        (println "Part 1:"))
   (->> codes
        flatten
        (pattern-length 1)
        (println "Part 2:"))))
