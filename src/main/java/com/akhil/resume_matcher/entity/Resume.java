package com.akhil.resume_matcher.entity;

// import com.fasterxml.jackson.annotation.JsonProperty;
// import org.springframework.data.annotation.Id;
// import org.springframework.data.mongodb.core.mapping.Document;
// import java.util.List;

// @Document(collection = "resumes")
// public class Resume {

//     @Id
//     private String id;

//     private String userId;

//     @JsonProperty("TITLE")
//     private String title;

//     @JsonProperty("TITLE2")
//     private String title2;

//     @JsonProperty("SUMMARY")
//     private List<String> summary;

//     @JsonProperty("AE")
//     private List<String> ae;

//     @JsonProperty("AE_ENV")
//     private String aeEnv;

//     @JsonProperty("EH")
//     private List<String> eh;

//     @JsonProperty("ED_ENV")
//     private String edEnv;

//     public String getId() { return id; }
//     public void setId(String id) { this.id = id; }

//     public String getUserId() { return userId; }
//     public void setUserId(String userId) { this.userId = userId; }

//     @JsonProperty("TITLE")
//     public String getTitle() { return title; }
//     public void setTitle(String title) { this.title = title; }

//     @JsonProperty("TITLE2")
//     public String getTitle2() { return title2; }
//     public void setTitle2(String title2) { this.title2 = title2; }

//     @JsonProperty("SUMMARY")
//     public List<String> getSummary() { return summary; }
//     public void setSummary(List<String> summary) { this.summary = summary; }

//     @JsonProperty("AE")
//     public List<String> getAe() { return ae; }
//     public void setAe(List<String> ae) { this.ae = ae; }

//     @JsonProperty("AE_ENV")
//     public String getAeEnv() { return aeEnv; }
//     public void setAeEnv(String aeEnv) { this.aeEnv = aeEnv; }

//     @JsonProperty("EH")
//     public List<String> getEh() { return eh; }
//     public void setEh(List<String> eh) { this.eh = eh; }

//     @JsonProperty("ED_ENV")
//     public String getEdEnv() { return edEnv; }
//     public void setEdEnv(String edEnv) { this.edEnv = edEnv; }
// }