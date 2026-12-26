import json
import re
import unittest
from pathlib import Path

INVENTORY = Path(__file__).parents[1] / "docs" / "ODY_PEREIRA_PACK_INVENTORY.json"
DOC = Path(__file__).parents[1] / "docs" / "OPTIFINE_COMPATIBILITY.md"

class PackInventoryTests(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.data = json.loads(INVENTORY.read_text(encoding="utf-8"))
        cls.entries = {entry["path"]: entry for entry in cls.data["files"]}
        cls.doc = DOC.read_text(encoding="utf-8")

    def test_expected_complete_archive_counts(self):
        self.assertEqual(3391, self.data["entry_count"])
        self.assertEqual(283, self.data["counts_by_extension"][".properties"])
        self.assertEqual(87, self.data["counts_by_extension"][".mcmeta"])
        self.assertEqual(11, self.data["counts_by_extension"][".json"])
        self.assertEqual(3003, self.data["counts_by_extension"][".png"])

    def test_each_properties_file_is_present_and_nonempty(self):
        files = [e for e in self.entries.values() if e["type"] == ".properties"]
        self.assertEqual(283, len(files))
        self.assertTrue(all(e.get("content", "").strip() for e in files))

    def test_every_literal_property_has_its_own_documentation_row(self):
        for key in self.data["property_keys"]:
            with self.subTest(property=key):
                self.assertIn(f"| `{key}` |", self.doc)

    def test_all_mcmeta_and_json_are_valid_and_listed(self):
        self.assertEqual(87, sum(e["type"] == ".mcmeta" for e in self.entries.values()))
        self.assertEqual(11, sum(e["type"] == ".json" for e in self.entries.values()))
        self.assertTrue(all("_parse_error" not in obj for obj in self.data["mcmeta"].values()))
        self.assertTrue(all("_parse_error" not in obj for obj in self.data["json"].values()))

    def test_archive_paths_are_unique_and_all_assets_are_accounted(self):
        paths = [e["path"] for e in self.data["files"]]
        self.assertEqual(len(paths), len(set(paths)))
        self.assertEqual(self.data["entry_count"], len(paths))

    def test_dependency_audit_records_all_missing_pack_textures(self):
        missing = self.data["dependency_audit"]["missing_references"]
        self.assertEqual(2, len(missing))
        self.assertEqual(
            {"allay.png", "starfield02.png"},
            {entry["value"] for entry in missing},
        )
if __name__ == "__main__":
    unittest.main()



