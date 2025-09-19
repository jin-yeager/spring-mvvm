package shop.ingong.demo;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import jakarta.servlet.http.HttpServletResponse;
import shop.ingong.myba.DaoEmp;
import shop.ingong.myba.EmpVO;

@CrossOrigin(origins = "http://localhost:5173")
@RestController
public class EmpController {

	@GetMapping("/emp_list.ajax")
	public Map<String, Object> ajax_emp_list(HttpServletResponse resp) throws IOException {
		System.out.println("emp_list.ajax");
		DaoEmp dm = new DaoEmp();
		ArrayList<EmpVO> list = dm.selectList();
		
		HashMap<String, Object> map = new HashMap();
		map.put("list", list);
		return map;
	}
	
	@GetMapping("/emp_detail.ajax")
	public Map<String, Object> ajax_emp_detail(@RequestParam String e_id,HttpServletResponse resp) throws IOException {
		
		System.out.println(e_id);
		DaoEmp dm = new DaoEmp();
		EmpVO vo = dm.select(new EmpVO(e_id, "", "", ""));
		
		
		HashMap<String, Object> map = new HashMap();
		map.put("vo", vo);
		return map;
	}
	
	@PostMapping("/emp_add.ajax")
	public Map<String, Object> ajax_emp_add(@RequestBody EmpVO pvo,HttpServletResponse resp) throws IOException {
		
		System.out.println(pvo);
		DaoEmp dm = new DaoEmp();
		int cnt = dm.insert(pvo);
		
		
		HashMap<String, Object> map = new HashMap();
		map.put("cnt", cnt);
		return map;
	}
	
	@PostMapping("/emp_mod.ajax")
	public Map<String, Object> ajax_emp_mod(@RequestBody EmpVO pvo,HttpServletResponse resp) throws IOException {
		
		System.out.println(pvo);
		DaoEmp dm = new DaoEmp();
		int cnt = dm.update(pvo);
		
		
		HashMap<String, Object> map = new HashMap();
		map.put("cnt", cnt);
		return map;
	}
	
	@PostMapping("/emp_del.ajax")
	public Map<String, Object> ajax_emp_del(@RequestBody EmpVO pvo,HttpServletResponse resp) throws IOException {
		
		System.out.println(pvo);
		DaoEmp dm = new DaoEmp();
		int cnt = dm.delete(pvo);
		
		
		HashMap<String, Object> map = new HashMap();
		map.put("cnt", cnt);
		return map;
	}
}





