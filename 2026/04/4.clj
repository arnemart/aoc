(ns aoc.2026.04.4
  (:require [aoc.common :refer [parse-input lines]]
            [blancas.kern.core :refer [many <|> letter sym*]]))

(defn repeats-work [char code pos len]
  (if (or (= char (nth code pos))
          (= \? (nth code pos)))
    (if (>= (- (count code) len) (inc pos))
      (recur char (drop len code) pos len)
      true)
    false))

(defn pattern-can-work [code len]
  (let [pattern (take len code)]
    (->> pattern
         (map-indexed
          (fn [i c]
            (or (= \? c)
                (repeats-work c code i len))))
         (every? true?))))

(defn pattern-length [code]
  (let [unique-letters (->> code (filter #(not= \? %)) set count)]
    (if (<= unique-letters 1)
      1
      (loop [len 2]
        (if (pattern-can-work code len)
          len
          (if (= len (count code))
              ##Inf
              (recur (inc len))))))))

(time
 (let [codes (parse-input (lines (many (<|> letter (sym* \?)))))]
   (->> codes
        (map pattern-length)
        (apply +)
        (println "Part 1:")
        )

   (->> codes
        flatten
        pattern-length
        (println "Part 2:"))))
