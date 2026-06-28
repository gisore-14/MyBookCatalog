package com.example.mybookcatalog;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class BookRepository {
    private static List<Book> allBooks = new ArrayList<>();

    static {
        // HISTORY
        allBooks.add(new Book("h1", "Historical Legacies", "The Pillars of Civilisation", "Prof. Robert Smith", 
            "Prof. Robert Smith is a renowned historian with over 30 years of research in Mediterranean cultures.", 
            Arrays.asList("History"), 
            "An in-depth analysis of the events and figures that shaped modern civilization, from the fall of Rome to the industrial revolution.", 
            "Analyze historical cause and effect; Understand power dynamics.", R.drawable.historical, 8, 
            "978-0143107491", "Academic Press", "Jan 2023", "2nd Revised", "English", 512, "Shelf H-4", "Hardcover", "12MB", "Adult", 4.8));
        
        allBooks.add(new Book("h2", "The War Twins", "Resilience in Chaos", "Elena Rossi", 
            "Elena Rossi is an investigative journalist based in Rome, specializing in WWII personal accounts.", 
            Arrays.asList("History", "Fiction"), 
            "Based on true events, this story follows two brothers on opposite sides of the Great War.", 
            "", R.drawable.thewartwins, 14, "978-7766554433", "Milano Press", "June 2021", "1st", "English", 420, "Shelf H-1", "Paperback", "4MB", "Adult", 4.7));

        allBooks.add(new Book("h3", "Years of Extinction", "Past and Future", "Marcus Vane", 
            "Marcus Vane is a paleobiologist known for his work on planetary cycles.", 
            Arrays.asList("History", "Science"), 
            "A historical account of the great extinctions that have shaped Earth.", 
            "Understand planetary cycles.", R.drawable.yearsofextinction, 10, 
            "978-5544332211", "Earth Sciences Pub", "Nov 2022", "1st", "English", 310, "Shelf S-5", "Hardcover", "15MB", "General", 4.4));

        // SCIENCE & TECH
        allBooks.add(new Book("s1", "Quantum Mirage", "The Illusion of Reality", "Lila Chen", 
            "Lila Chen is a theoretical physicist and a lead developer in quantum simulation.", 
            Arrays.asList("Science", "Technology & ICT"), 
            "In a future where time travel is illegal, a young coder discovers a glitch in reality.", 
            "Intro to quantum decoherence.", R.drawable.quantummirage, 15, 
            "978-1122334455", "Future Media", "Oct 2022", "1st", "English", 280, "Shelf S-2", "eBook", "2MB", "12+", 4.7));

        allBooks.add(new Book("s2", "Natural Technology", "Biomimicry in Action", "Dr. Sarah Chen", 
            "Dr. Sarah Chen is a bio-engineer at MIT with a focus on sustainable materials.", 
            Arrays.asList("Science", "Technology & ICT"), 
            "How nature's own systems can inspire the next generation of eco-friendly technology.", 
            "Identify biomimetic designs.", R.drawable.naturaltechnology, 22, 
            "978-0099887766", "EcoPress", "Aug 2021", "1st", "English", 340, "Shelf S-1", "Paperback", "8MB", "General", 4.5));

        // FICTION
        allBooks.add(new Book("f1", "The Last Ember", "A Marcus Reed Mystery", "Daniel Roth", 
            "Daniel Roth is a master of the archaeological thriller.", 
            Arrays.asList("Fiction", "Mystery"), 
            "A lost scroll reveals the location of an ancient city long thought to be a myth.", 
            "", R.drawable.thelastember, 12, "978-0143107491", "Independent Press", "May 2021", "1st", "English", 352, "Shelf A-1", "Paperback", "5MB", "Adult", 4.6));

        allBooks.add(new Book("f2", "Neon Ghosts", "", "Viktor Kael", 
            "Viktor Kael is a cyberpunk enthusiast and speculative fiction author.", 
            Arrays.asList("Fiction", "Technology & ICT"), 
            "Digital entities haunt the neon-drenched underworld of Neo-Tokyo.", 
            "", R.drawable.neonghosts, 5, "978-3344556677", "Cyber Books", "June 2023", "1st", "English", 400, "Shelf C-9", "Paperback", "6MB", "18+", 4.4));

        allBooks.add(new Book("f3", "Inkbound Chronicles", "The Lost Library", "J.R. Faulkner", 
            "J.R. Faulkner creates worlds where stories have physical power.", 
            Arrays.asList("Fiction", "Fantasy"), 
            "Ancient books open portals to dangerous realms.", 
            "", R.drawable.inkboundchroniclesofthelostlibrary, 14, "978-1122339900", "Mythos Press", "Nov 2021", "1st", "English", 420, "Shelf F-5", "Hardcover", "8MB", "General", 4.6));

        // WELLNESS
        allBooks.add(new Book("w1", "The Mind Sculptor", "Reshape your Reality", "Dr. Evan Shaw", 
            "Dr. Evan Shaw is a leading clinical psychologist specializing in neuroplasticity.", 
            Arrays.asList("Wellness & Psychology"), 
            "A guide to reshaping your brain for better health and achievement.", 
            "Understand neuroplasticity mechanics.", R.drawable.themindsculptor, 20, 
            "978-5566778899", "Health Hub", "Feb 2024", "1st", "English", 310, "Shelf W-1", "Paperback", "4MB", "General", 4.9));

        allBooks.add(new Book("w2", "Positive Psychology", "Flourishing Lives", "Prof. Alice Wright", 
            "Prof. Alice Wright is a researcher in positive psychology.", 
            Arrays.asList("Wellness & Psychology"), 
            "A approach to happiness focusing on strengths and virtues.", 
            "Learn happiness frameworks.", R.drawable.positivepsychology, 25, 
            "978-2233445566", "Happiness Press", "Mar 2023", "1st", "English", 290, "Shelf W-2", "Paperback", "3MB", "General", 4.7));

        // ACADEMIC
        allBooks.add(new Book("a1", "Electrical Transformers", "Theory and Maintenance", "Eng. David Mwangi", 
            "Eng. David Mwangi is a senior electrical engineer with 20 years of experience.", 
            Arrays.asList("Academic & TVET Study", "Technology & ICT"), 
            "A manual on the maintenance and design of power transformers.", 
            "Master transformer cooling systems.", R.drawable.electricaltransformers, 5, 
            "978-0099887766", "TVET Books Ke", "Aug 2020", "4th", "English", 450, "Shelf T-1", "Paperback", "15MB", "Professional", 4.9));
    }

    public static List<Book> getAllBooks() {
        return allBooks;
    }

    public static List<Book> getBooksByCategory(String category) {
        List<Book> filtered = new ArrayList<>();
        for (Book b : allBooks) {
            if (b.getGenres().contains(category)) {
                filtered.add(b);
            }
        }
        return filtered;
    }

    public static List<Book> getRelatedBooks(Book book) {
        List<Book> related = new ArrayList<>();
        String primaryGenre = book.getGenres().get(0);
        for (Book b : allBooks) {
            if (!b.getId().equals(book.getId()) && b.getGenres().contains(primaryGenre)) {
                related.add(b);
                if (related.size() >= 5) break;
            }
        }
        return related;
    }
}
