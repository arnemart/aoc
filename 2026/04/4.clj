(ns aoc.2026.04.4
  (:require [aoc.common :refer [parse-input lines zip]]
            [blancas.kern.core :refer [many <|> letter sym*]]))

(defn pad [n l]
  (concat l (take n (repeat \?))))

(defn unique-colors [code]
  (let [count (->> code set (filter #(not= \? %)) count)]
    (if (zero? count) 1 count)))

(defn only-one [code]
  (->> code unique-colors (>= 1)))

(defn pattern-fits [code len]
  (->> code
       (pad (- len (mod (count code) len)))
       (partition len)
       (apply zip)
       (every? only-one)))

(defn pattern-length [code]
  (let [start (unique-colors code)]
    (->> (range)
         (map #(+ % start))
         (filter #(pattern-fits code %))
         first)))

(let [codes (parse-input (lines (many (<|> letter (sym* \?)))))]
  (->> codes
       (map pattern-length)
       (apply +)
       (println "Part 1:"))
  (->> codes
       flatten
       pattern-length
       (println "Part 2:")))
