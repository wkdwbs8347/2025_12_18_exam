package com.example.exam.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Article {
	private String id;
	private String regDate;
	private String updateDate;
	private String memberId;
	private String name;
	private String title;
	private String content;
}
