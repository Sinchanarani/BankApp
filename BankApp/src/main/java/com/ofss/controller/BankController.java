package com.ofss.controller;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;
import com.ofss.model.Bank;
import com.ofss.service.BankService;
@RestController
public class BankController {
	@Autowired
	private BankService bankService;
	
	// API to add a bank
	// http://localhost:8184/banks
	// POST 
//	@RequestMapping(value="/banks", method=RequestMethod.POST)
//	public ResponseEntity<Object> addABank(Bank bank) {
//		return bankService.addABank(bank);
//	}
	
	// API 1 to list all the banks by get(GET)
		@GetMapping("/banks")
		public List<Bank> listAllBanks() {
			return bankService.listBanks();
		}
		
		// API 2 to get bank by id(GET)
		@GetMapping("/banks/id/{bankId}")
		public ResponseEntity<Bank> getBankById(@PathVariable int bankId) {
		    Bank bank = bankService.getBankById(bankId);
		    return ResponseEntity.ok(bank);
		}
		
		// API 3 to delete the bank by id(DELETE)
		@RequestMapping(value="/banks/id/{bankId}", method=RequestMethod.DELETE)
		public ResponseEntity<Object> deleteById(@PathVariable("bankId") int bankId){
			return bankService.deleteABankById(bankId);
		}
		
		
		//API 4 to add a bank(POST)
		@PostMapping("/banks")
		public ResponseEntity<String> addABank(@RequestBody Bank bank) {
		    Bank savedBank = bankService.addABank(bank);
		    return ResponseEntity.ok("Bank added successfully!"); // wrap the Bank object in ResponseEntity
		}
		
		// API 5 to complete update (PUT)
		@PutMapping("/banks/{bankId}")
		public ResponseEntity<Object> updateBank(
		        @PathVariable int bankId,
		        @RequestBody Bank bankDetails) {
		    return bankService.updateBank(bankId, bankDetails);
		}
		
		//API 6 to partial update (PATCH)
		@PatchMapping("/banks/id/{id}")
		public ResponseEntity<Object> patchBank(@PathVariable("id") int bankId, @RequestBody Bank updatedBank) {
		    return bankService.patchBankById(bankId, updatedBank);
		}
}