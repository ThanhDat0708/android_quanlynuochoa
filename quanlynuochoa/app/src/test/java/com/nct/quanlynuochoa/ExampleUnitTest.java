package com.nct.quanlynuochoa;

import org.junit.Test;

import static org.junit.Assert.*;

public class ExampleUnitTest {
    @Test
    public void validate_validNuocHoa_shouldPass() {
        NuocHoa nuocHoa = new NuocHoa("NH001", "Chanel No.5", "Chanel", 2950000, 100, "Nữ", "Mô tả");

        ValidationResult result = NuocHoaValidator.validate(nuocHoa);

        assertTrue(result.isValid());
    }

    @Test
    public void validate_missingTen_shouldFail() {
        NuocHoa nuocHoa = new NuocHoa("NH002", "", "Dior", 2650000, 100, "Nam", "Mô tả");

        ValidationResult result = NuocHoaValidator.validate(nuocHoa);

        assertFalse(result.isValid());
        assertEquals("Tên nước hoa không được để trống.", result.getMessage());
    }

    @Test
    public void catalog_add_update_delete_shouldWork() {
        NuocHoaCatalog catalog = new NuocHoaCatalog();
        NuocHoa item = new NuocHoa("NH001", "Bright Crystal", "Versace", 2150000, 90, "Nữ", "Ngọt dịu");

        assertTrue(catalog.add(item).isValid());
        assertEquals(1, catalog.getItems().size());

        ValidationResult updateResult = catalog.update("NH001", new NuocHoa("NH001", "Bright Crystal EDT", "Versace", 2250000, 100, "Nữ", "Phiên bản mới"));
        assertTrue(updateResult.isValid());
        assertEquals("Bright Crystal EDT", catalog.findByMa("NH001").getTen());

        assertTrue(catalog.delete("NH001"));
        assertEquals(0, catalog.getItems().size());
    }

    @Test
    public void catalog_rejectDuplicateMa_shouldFail() {
        NuocHoaCatalog catalog = new NuocHoaCatalog();
        assertTrue(catalog.add(new NuocHoa("NH001", "A", "B", 1, 1, "Unisex", "" )).isValid());

        ValidationResult result = catalog.add(new NuocHoa("NH001", "B", "C", 2, 2, "Unisex", ""));

        assertFalse(result.isValid());
        assertEquals("Mã nước hoa đã tồn tại.", result.getMessage());
    }
}