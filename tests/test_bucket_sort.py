import sys
import unittest
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
sys.path.insert(0, str(ROOT / "src"))
from bucket_sort import standard_bucket_sort
from data_loader import load_and_clean_vgsales


class BucketSortTests(unittest.TestCase):
    def test_small_inputs(self):
        for algorithm in (standard_bucket_sort,):
            for values in ([], [1.0], [2.0, 2.0, 2.0], [82.74, 0, 50.29, 0.01, 50.29], [3, 2, 1], [1, 2, 3]):
                with self.subTest(algorithm=algorithm.__name__, values=values):
                    original = values.copy()
                    self.assertEqual(algorithm(values), sorted(values))
                    self.assertEqual(values, original)
                    self.assertEqual(algorithm(values)[::-1], sorted(values, reverse=True))

    def test_dataset(self):
        df = load_and_clean_vgsales(ROOT / "data/vgsalesUpdated.csv")
        self.assertEqual(len(df), 16640)
        self.assertIn(50.29, df["Global_Sales"].tolist())
        values = df["Global_Sales"].tolist()
        for algorithm in (standard_bucket_sort,):
            self.assertEqual(algorithm(values)[::-1], sorted(values, reverse=True))


if __name__ == "__main__":
    unittest.main(verbosity=2)
