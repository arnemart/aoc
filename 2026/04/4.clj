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

(defn pattern-length [code]
  (->> (range)
       (map inc)
       (filter #(pattern-fits code %))
       first))

(let [codes (parse-input (lines (many (<|> letter (sym* \?)))))]
  (->> codes
       (map pattern-length)
       (apply +)
       (println "Part 1:"))
  (->> codes
       flatten
       pattern-length
       (println "Part 2:")))
