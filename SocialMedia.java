// SocialMedia
// __________________________
// - posts : ArrayList<String>
// _______________________________________
// + SocialMedia(filename : String) 1pts
// + postsWithLength(minLength : int) : int 2pt
// + postsWithHashtag(hashtag : String) : ArrayList<String> 2pt
// + main(args : String[]) : void 5pts

import java.util.ArrayList;

public class SocialMedia {
    private ArrayList<String> posts;

    public SocialMedia(String filename) {
        posts = FileOperator.getStringData(filename);
    }

    public int postsWithLength(int minLength) {
        int count = 0;
        // for index loop:
        // for (int i = 0; i < posts.size(); i++) {
        // String post = posts.get(i);
        // if (post.length() >= minLength) {
        // count++;
        // }
        // }

        // for each loop:
        for (String post : posts) {
            if (post.length() >= minLength) {
                count++;
            }
        }

        return count;
    }

    public ArrayList<String> postsWithHashtag(String hashtag) {
        ArrayList<String> list = new ArrayList<String>();
        for (String post : posts) {
            if (post.indexOf(hashtag) != -1) {
                list.add(post);
            }

        }
        return list;
    }

    public String toString() {
        return "Social Media";
    }

    public static void main(String[] args) {
        System.out.println("=== TESTING SAMPLE1.TXT ===");
        SocialMedia s1 = new SocialMedia("sample1.txt");
        System.out.println("Posts with at least 50 characters: " + s1.postsWithLength(50));
        System.out.println("Posts with at least 70 characters: " + s1.postsWithLength(70));
        System.out.println("Posts with #java: " + s1.postsWithHashtag("#Java"));
        System.out.println();
        System.out.println(s1);

        System.out.println();
        System.out.println("=== TESTING SAMPLE2.TXT ===");
        SocialMedia s2 = new SocialMedia("sample2.txt");
        System.out.println("Posts with at least 80 characters: " + s2.postsWithLength(80));
        System.out.println("Posts with #marvel: " + s2.postsWithHashtag("#Marvel"));
        System.out.println();
        System.out.println(s2);
    }

}
