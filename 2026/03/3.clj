(ns aoc.2026.03.3
  (:require [aoc.common :refer [parse-input points]]
            [clojure.math.combinatorics :refer [cartesian-product]]))

(defn rotated-squares [[[y1 x1] [y2 x2] [y3 x3] [y4 x4]]]
  (->> (range (- y4 y1))
       (map #(vector [y1 (+ x1 %)]
                     [(+ y2 %) x2]
                     [(- y3 %) x3]
                     [y4 (- x4 %)]))))

(let [grid (->> (parse-input points)
                (filter #(= \# (first %)))
                (map last)
                set)
      max-p (->> grid (map first) (apply max))
      potential-squares
      (->> (cartesian-product (range max-p) (range max-p))
           (mapcat (fn [[y x]]
                     (->> (range 1 (inc (- max-p (max y x))))
                          (map (fn [d]
                                 [[y x] [y (+ x d)] [(+ y d) x] [(+ y d) (+ x d)]]))))))]
  (time
   (->> potential-squares
        (filter #(every? (partial contains? grid) %))
        count
        (println "Part 1:")))
  (time
   (->> potential-squares
        (mapcat rotated-squares)
        (filter #(every? (partial contains? grid) %))
        count
        (println "Part 2:"))))
