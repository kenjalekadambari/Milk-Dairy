package com.example.Milkdemo.Service;

import com.example.Milkdemo.MilkModel.DairyOwner;
import com.example.Milkdemo.MilkRepository.DairyOwnerRepository;
import com.example.Milkdemo.MilkService.DairyOwnerServiceImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class DairyOwnerServiceImpTest {

    @Mock
    private DairyOwnerRepository dairyOwnerRepository;

    @InjectMocks
    private DairyOwnerServiceImp dairyOwnerService;

    private DairyOwner dairyOwner;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);
        dairyOwner = new DairyOwner();
        dairyOwner.setOrderId(1);
        dairyOwner.setOwnerName("Ravi");
        dairyOwner.setOwnerMobileno("9876543210");
        dairyOwner.setAddress("Pune");
        dairyOwner.setDate(LocalDate.now());
        dairyOwner.setMilkOrderAmount(100.0);
        dairyOwner.setTodaysCollection(500.0);
    }

    @Test
    void testSaveDairyOwner_Success() {
        when(dairyOwnerRepository.save(dairyOwner)).thenReturn(dairyOwner);

        DairyOwner saved = dairyOwnerService.saveDairyOwner(dairyOwner);
        assertNotNull(saved);
        assertEquals("Ravi", saved.getOwnerName());
    }

    @Test
    void testSaveDairyOwner_InvalidName() {
        dairyOwner.setOwnerName(" ");
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> dairyOwnerService.saveDairyOwner(dairyOwner));
        assertEquals("Owner name must not be empty or null.", exception.getMessage());
    }

    @Test
    void testSaveDairyOwner_InvalidMobileNo() {
        dairyOwner.setOwnerMobileno("1234"); // Invalid
        Exception exception = assertThrows(IllegalArgumentException.class,
                () -> dairyOwnerService.saveDairyOwner(dairyOwner));
        assertEquals("Mobile number must be exactly 10 digit", exception.getMessage());
    }

    @Test
    void testGetDairyOwnerById_Found() {
        when(dairyOwnerRepository.findById(1)).thenReturn(Optional.of(dairyOwner));

        DairyOwner result = dairyOwnerService.getDairyOwnerById(1);
        assertNotNull(result);
        assertEquals(1, result.getOrderId());
    }

    @Test
    void testGetDairyOwnerById_NotFound() {
        when(dairyOwnerRepository.findById(99)).thenReturn(Optional.empty());

        DairyOwner result = dairyOwnerService.getDairyOwnerById(99);
        assertNull(result);
    }

    @Test
    void testDeleteDairyOwnerById_Success() {
        when(dairyOwnerRepository.existsById(1)).thenReturn(true);

        boolean result = dairyOwnerService.deleteDairyOwnerById(1);
        assertTrue(result);
        verify(dairyOwnerRepository).deleteById(1);
    }

    @Test
    void testDeleteDairyOwnerById_NotFound() {
        when(dairyOwnerRepository.existsById(2)).thenReturn(false);

        boolean result = dairyOwnerService.deleteDairyOwnerById(2);
        assertFalse(result);
        verify(dairyOwnerRepository, never()).deleteById(anyInt());
    }

    @Test
    void testUpdateDairyOwner_Success() {
        DairyOwner updated = new DairyOwner();
        updated.setOwnerName("Updated Name");
        updated.setOwnerMobileno("9876543210");
        updated.setAddress("Mumbai");
        updated.setDate(LocalDate.now());
        updated.setMilkOrderAmount(120.0);
        updated.setTodaysCollection(550.0);

        when(dairyOwnerRepository.findById(1)).thenReturn(Optional.of(dairyOwner));
        when(dairyOwnerRepository.save(any(DairyOwner.class))).thenReturn(updated);

        DairyOwner result = dairyOwnerService.updateDairyOwner(1, updated);
        assertNotNull(result);
        assertEquals("Updated Name", result.getOwnerName());
        assertEquals("Mumbai", result.getAddress());
    }

    @Test
    void testUpdateDairyOwner_NotFound() {
        when(dairyOwnerRepository.findById(1)).thenReturn(Optional.empty());

        DairyOwner result = dairyOwnerService.updateDairyOwner(1, dairyOwner);
        assertNull(result);
    }
}
