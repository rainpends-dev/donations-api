(ns donations.core)

(defn total-paid
  "Sums the :amount of donations whose :status is :paid."
  [ds]
  (->> ds
       (filter #(= :paid (:status %)))
       (map :amount)
       (reduce + 0)))
