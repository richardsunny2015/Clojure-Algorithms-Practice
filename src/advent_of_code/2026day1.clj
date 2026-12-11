(ns advent-of-code.2026day1
  (:require [clojure.java.io :as io]
            [clojure.pprint :as pprint]))

(defn- get-top-3-product
  [comp]
  (with-open [r (io/reader (io/resource "2026_day1_input.txt"))]
    (->> (line-seq r)
         (map Integer/parseInt)
         (reduce
          (fn [acc x]
            (update acc x (fnil inc 0)))
          {})
         (sort-by second comp)
         (take 3)
         (map first)
         (apply *)
         (println))))

(defn part-1
  []
  (get-top-3-product >))

(defn part-2
  []
  (get-top-3-product <))


