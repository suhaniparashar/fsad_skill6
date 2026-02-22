package klu.SpringBoot_Skill_6;



import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Libraryontroller {
	

	
		private String bookstitle;
		@GetMapping("/welcome")
		public String getLibrary()
		{
			return "welcome ro my library";
		}
		@GetMapping("/count")
		public int count()
		{
			return 10;
		}
		@GetMapping("/price")
		public double getbookprice()
		{
			return 987.987;
		}
		@GetMapping("/book/{Id}")
		public String getbookId(@PathVariable int Id)
		{
			return "Book Id " + Id  + ",Title: sample Book";

		}
		@GetMapping("/search")
		public String searchBook(@RequestParam String title)
		{
			return "searching for book: " + title;
		}
		
		@GetMapping("/author/{name}")
		public String getAuthor(@PathVariable String name)
		{
			return "my favirote  Author is: " + name;

		}
}
