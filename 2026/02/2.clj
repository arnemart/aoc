(ns aoc.2026.02.2
  (:require [aoc.common :refer [parse-input]]
            [blancas.kern.core :refer [many letter]]
            [clojure.string :refer [index-of]]))

(defn walk [waypoints pattern]
  (loop [distance 0 [waypoint & rest] waypoints [_first & pattern] pattern]
    (let [i (.indexOf pattern waypoint)]
      (if (empty? rest)
        (+ i 1 distance)
        (recur (+ i 1 distance) rest (drop i pattern))))))

(let [prog (parse-input (many letter))
      pattern (cycle "roygbv")
      sorted-prog (sort-by
                   #(index-of "rvbgyo" %)
                   prog)]

  (println "Part 1:" (walk prog pattern))
  (println "Part 2:" (walk sorted-prog pattern)))
