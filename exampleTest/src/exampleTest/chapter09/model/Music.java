package exampleTest.chapter09.model;

import java.util.Objects;

public class Music implements Comparable<Music>{
  //멤변
	private String title;
	private String singer; 
  //생성자
	public Music() {
		this(null, null);
	}
	public Music(String title, String singer) {
		super();
		this.title = title;
		this.singer = singer;
	}
  //겟터,셋터,오버라이딩(equals,hashcode,toString))
	public String getTitle() {
		return title;
	}
	public void setTitle(String title) {
		this.title = title;
	}
	public String getSinger() {
		return singer;
	}
	public void setSinger(String singer) {
		this.singer = singer;
	}
	@Override
	public int hashCode() {
		return Objects.hash(this.title, this.singer);
	}
	@Override
	public boolean equals(Object obj) {
		if (!(obj instanceof Music)) {
			return false;
		}
		Music music = (Music)obj; 
		return this.title.equals(music.title) && this.singer.equals(music.singer);
	}
	@Override
	public int compareTo(Music m) {
		int result = this.title.compareTo(m.title);
		if(result != 0) {
			return result; 
		}
		return this.singer.compareTo(m.singer);
	}
	@Override
	public String toString() {
		return "[" + title + ", " + singer + "]";
	}
	
}






