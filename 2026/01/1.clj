(ns aoc.2026.01.1
  (:require
   [aoc.common :refer [lines parse-input tee]]
   [blancas.kern.core :refer [dec-num]]))

(->> (parse-input (lines dec-num))
     frequencies
     (sort-by second)
     (map first)
     (tee
      [#(->> % reverse (take 3) (apply *) (println "Part 1:"))
       #(->> % (take 3) (apply *) (println "Part 2:"))]))
