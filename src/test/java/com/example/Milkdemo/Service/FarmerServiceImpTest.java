package com.example.Milkdemo.Service;

import com.example.Milkdemo.MilkModel.Farmer;
import com.example.Milkdemo.MilkRepository.FarmerRepository;
import com.example.Milkdemo.MilkService.FarmerServiceImp;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.time.LocalDate;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class FarmerServiceImpTest {

    @Mock
    private FarmerRepository farmerRepository;

    @InjectMocks
    private FarmerServiceImp farmerService;

    private Farmer farmer;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this);

        farmer = new Farmer();
        farmer.setFarmerId(1);
        farmer.setFarmerName("Suresh");
        farmer.setFarmerMoblieno("9876543210");
        farmer.setFarmerAddress("Pune");
        farmer.setDate(LocalDate.now());
        farmer.setMilkDispatch(12.5);
        farmer.setTotalAmount(1500.0);
    }

    @Test
    void testSaveFarmer_Success() {
        when(farmerRepository.save(farmer)).thenReturn(farmer);

        Farmer saved = farmerService.saveFarmer(farmer);
        assertNotNull(saved);
        assertEquals("Suresh", saved.getFarmerName());
        verify(farmerRepository, times(1)).save(farmer);
    }

    @Test
    void testSaveFarmer_InvalidName() {
        farmer.setFarmerName("");
        Exception ex = assertThrows(IllegalArgumentException.class, () -> farmerService.saveFarmer(farmer));
        assertEquals("Farmer name must not be empty or null ", ex.getMessage());
    }

    @Test
    void testSaveFarmer_InvalidMobileNumber() {
        farmer.setFarmerMoblieno("123");
        Exception ex = assertThrows(IllegalArgumentException.class, () -> farmerService.saveFarmer(farmer));
        assertEquals("Mobile number must be exactly 10 digit", ex.getMessage());
    }

    @Test
    void testSaveFarmer_InvalidAddress() {
        farmer.setFarmerAddress("");
        Exception ex = assertThrows(IllegalArgumentException.class, () -> farmerService.saveFarmer(farmer));
        assertEquals("Farmer Address must not be empty", ex.getMessage());
    }

    @Test
    void testSaveFarmer_InvalidMilkDispatch() {
        farmer.setMilkDispatch(-1.0);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> farmerService.saveFarmer(farmer));
        assertEquals("Milk dispatch amount must be 0 or positive number", ex.getMessage());
    }

    @Test
    void testSaveFarmer_NullTotalAmount() {
        farmer.setTotalAmount(null);
        Exception ex = assertThrows(IllegalArgumentException.class, () -> farmerService.saveFarmer(farmer));
        assertEquals("Total amount must not be null", ex.getMessage());
    }

    @Test
    void testGetFarmerById_Found() {
        when(farmerRepository.findById(1)).thenReturn(Optional.of(farmer));

        Farmer result = farmerService.getFarmerById(1);
        assertNotNull(result);
        assertEquals("Suresh", result.getFarmerName());
    }

    @Test
    void testGetFarmerById_NotFound() {
        when(farmerRepository.findById(1)).thenReturn(Optional.empty());

        Farmer result = farmerService.getFarmerById(1);
        assertNull(result);
    }

    @Test
    void testDeleteFarmerById_Exists() {
        when(farmerRepository.existsById(1)).thenReturn(true);

        boolean result = farmerService.deleteFarmerById(1);
        assertTrue(result);
        verify(farmerRepository, times(1)).deleteById(1);
    }

    @Test
    void testDeleteFarmerById_NotExists() {
        when(farmerRepository.existsById(1)).thenReturn(false);

        boolean result = farmerService.deleteFarmerById(1);
        assertFalse(result);
        verify(farmerRepository, never()).deleteById(1);
    }

    @Test
    void testUpdateFarmer_Success() {
        Farmer updated = new Farmer();
        updated.setFarmerName("Ramesh");
        updated.setFarmerMoblieno("9999999999");
        updated.setFarmerAddress("Mumbai");
        updated.setDate(LocalDate.now());
        updated.setMilkDispatch(20.0);
        updated.setTotalAmount(2500.0);

        when(farmerRepository.findById(1)).thenReturn(Optional.of(farmer));
        when(farmerRepository.save(any(Farmer.class))).thenReturn(updated);

        Farmer result = farmerService.updateFarmer(1, updated);
        assertNotNull(result);
        assertEquals("Ramesh", result.getFarmerName());
        assertEquals("Mumbai", result.getFarmerAddress());
    }

    @Test
    void testUpdateFarmer_NotFound() {
        when(farmerRepository.findById(1)).thenReturn(Optional.empty());

        Farmer result = farmerService.updateFarmer(1, farmer);
        assertNull(result);
    }
}
