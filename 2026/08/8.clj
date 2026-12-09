(ns aoc.2026.08.8
  (:require [aoc.common :refer [parse-input any-word]]
            [blancas.kern.core :refer [<*> << token* >> new-line* dec-num]]
            [clojure.math.numeric-tower :refer [exact-integer-sqrt]]))

(defn triangle [i]
  (let [row (quot (- (first (exact-integer-sqrt (inc (* 8 i)))) 1) 2)]
    (- (quot (* row (+ row 5)) 2) i)))

(defn find-pw-letter [seed seed-len n]
  (if (< n seed-len)
    (nth seed n)
    (recur seed seed-len (triangle (- n seed-len)))))

(defn find-pw [seed start length]
  (->> (range start (+ start length))
       (map #(find-pw-letter seed (count seed) (dec %)))
       (apply str)))

(let [[seed start length]
      (parse-input (<*> (<< (>> (token* "Seed: ") any-word) new-line*)
                        (<< (>> (token* "Password start: ") dec-num) new-line*)
                        (>> (token* "Password length: ") dec-num)))]

  (println "Part 1:" (find-pw seed start length))
  (println "Part 2:" (find-pw seed (+ start 100000000000000) length)))
