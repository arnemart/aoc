(ns aoc.2026.10.10
  (:require [aoc.astar :refer [astar]]
            [aoc.common :refer [points read-input zip manhattan]]
            [blancas.kern.core :refer [value]]))

(defn find-neighbors-or-same [labyrinth [y x]]
  (->> [[(dec y) x] [y (inc x)] [(inc y) x] [y (dec x)]]
       (map (fn [p] [p (get labyrinth p)]))
       (map #(if (and (some? (last %))
                      (not= \# (last %)))
               %
               [[y x] \@]))
       (map first)))

(defn find-neighbors [labyrinth p]
  (->> (find-neighbors-or-same labyrinth p)
       (filter #(not= p %))))

(defn find-path [labyrinth robot shelter]
  (:cost (astar :start robot
                :is-end #(= \S (get labyrinth %))
                :get-neighbors (partial find-neighbors labyrinth)
                :heuristic #(manhattan % shelter))))

(defn find-things [what labyrinth]
  (->> labyrinth
       (filter #(= what (last %)))
       (map first)))

(defn find-all-paths-in-labyrinth [labyrinth]
  (let [robots (find-things \@ labyrinth)
        shelters (find-things \S labyrinth)]
    (->> robots
         (map-indexed #(find-path labyrinth %2 (nth shelters %1)))
         (apply +))))

(defn find-broadcast-neighbors [labyrinth robots]
  (->> robots
       (map (partial find-neighbors-or-same labyrinth))
       (apply zip)
       (filter #(not= robots %))))

(defn find-broadcast-paths [labyrinth]
  (let [robots (find-things \@ labyrinth)
        shelters (find-things \S labyrinth)]
    (:cost (astar :start robots
                  :is-end (fn [robots] (every? #(= \S (get labyrinth %)) robots))
                  :get-neighbors (partial find-broadcast-neighbors labyrinth)
                  :heuristic (fn [robots]
                               (->> robots
                                    (map-indexed #(find-path labyrinth %2
                                                             (nth shelters %1)))
                                    (apply max)))))))

(let [labyrinths (->> (read-input :split-with #"\n\n")
                      (map #(value points %))
                      (map #(->> %
                                 (map reverse)
                                 (map vec)
                                 (into {}))))]
  (->> labyrinths
       (map find-all-paths-in-labyrinth)
       (apply *)
       (println "Part 1:"))

  ;; Don't let Sam Altman see how much ram this uses
  (->> labyrinths
       (pmap find-broadcast-paths)
       (apply *)
       (println "Part 2:")))
