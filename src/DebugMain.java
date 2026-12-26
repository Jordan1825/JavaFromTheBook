
// Class to test PatientPriorityQueue
public class DebugMain {
    public static void main(String[] args) {
        // Creation of priority queue
        PatientPriorityQueue hospitalWaitingRoom = new PatientPriorityQueue();

        // Enqueuing a number of patients
        hospitalWaitingRoom.enqueue(new Patient("Cassidy", "Stokes", 30, 3));// should be 9
        hospitalWaitingRoom.enqueue(new Patient("Connor", "Doyle", 52, 12)); // should be 4
        hospitalWaitingRoom.enqueue(new Patient("Jack", "Willis", 21, 5));   // should be 8
        hospitalWaitingRoom.enqueue(new Patient("Ruby", "Ray", 17, 1));      // should be 10
        hospitalWaitingRoom.enqueue(new Patient("Robin", "Marin", 66, 7));   // should be 7
        hospitalWaitingRoom.enqueue(new Patient("Paula", "Beck", 80, 20));   // should be 1
        hospitalWaitingRoom.enqueue(new Patient("Iker", "Frost", 43, 15));   // should be 2
        hospitalWaitingRoom.enqueue(new Patient("Alex", "Hines", 20, 14));   // should be 3
        hospitalWaitingRoom.enqueue(new Patient("Harley", "Clay", 15, 10));  // should be 5
        hospitalWaitingRoom.enqueue(new Patient("Kelley", "Houston", 45, 8));// should be 6

        // Dequeueing all items and printing them out; MAKE SURE THEY ARE IN ORDER
        int index = 1;
        while (hospitalWaitingRoom.getSize() > 0) {
            Patient thisPatient = hospitalWaitingRoom.dequeue();
            System.out.println("Patient " + index + ":");
            System.out.println(thisPatient);
            index++;
        }


    }

}



// adjusted priority queue take from ch 24.10
class PatientPriorityQueue {
    private PatientHeap heap;

    public PatientPriorityQueue() {
        heap = new PatientHeap();
    }

    public void enqueue(Patient newObject) {
        heap.add(newObject);
    }

    public Patient dequeue() {
        return heap.remove();
    }

    public int getSize() {
        return heap.getSize();  //***** was returning boolean but needed an int getSize() returns int.*****
    }
}


// Adjusted Heap taken from ch 23.6.4
class PatientHeap {
    private java.util.ArrayList<Patient> list = new java.util.ArrayList<>();
    private java.util.Comparator<? super Patient> c;

    /** Create a default heap using a natural order for comparison */
    public PatientHeap() {
        this.c = (e1, e2) -> ((Comparable<Patient>)e1).compareTo(e2);
    }



    /** Add a new object into the heap */
    public void add(Patient newObject) {
        list.add(newObject); // Append to the heap
        int currentIndex = list.size() - 1; // The index of the last node

        while (currentIndex > 0) {
            int parentIndex = (currentIndex - 1) / 2;
            // Swap if the current object is greater than its parent
            if (c.compare(list.get(currentIndex),
                    list.get(parentIndex)) > 0) { // *** Comparator symbol needs flipped. Two methods working against each other add and remove. ***
                Patient temp = list.get(currentIndex);
                list.set(currentIndex, list.get(parentIndex));
                list.set(parentIndex, temp);
            }
            else
                break; // the tree is a heap now

            currentIndex = parentIndex;
        }
    }

    /** Remove the root from the heap */
    public Patient remove() {
        if (list.size() == 0) return null;

        Patient removedObject = list.get(0);
        list.set(0, list.get(list.size() - 1));
        list.remove(list.size() - 1);

        int currentIndex = 0;
        while (currentIndex < list.size()) {
            int leftChildIndex = 2 * currentIndex + 1;
            int rightChildIndex = 2 * currentIndex + 2;

            // Find the maximum between two children
            if (leftChildIndex >= list.size()) break; // The tree is a heap
            int maxIndex = leftChildIndex;
            if (rightChildIndex < list.size()) {
                if (c.compare(list.get(maxIndex),
                        list.get(rightChildIndex)) < 0) {
                    maxIndex = rightChildIndex;
                }
            }

            // Swap if the current node is less than the maximum
            if (c.compare(list.get(currentIndex),
                    list.get(maxIndex)) < 0) {
                Patient temp = list.get(maxIndex);
                list.set(maxIndex, list.get(currentIndex));
                list.set(currentIndex, temp);
                currentIndex = maxIndex;
            }
            else
                break; // The tree is a heap
        }

        return removedObject;
    }

    /** Get the number of nodes in the tree */
    public int getSize() {
        return list.size();
    }

    /** Return true if heap is empty */
    public boolean isEmpty() {
        return list.size() == 0;
    }
}


// Custom Data Type For Patients
class Patient implements Comparable<Patient> {
    public String firstName;
    public String lastName;
    public int age;

    // A larger value indicates they are more in need of immediate care
    // For instance, someone who just has a bruise would be 2; someone who lost a limb is at 20
    public int clinicalNeedLevel;

    /** Create a Patient object given info except clinical need level*/
    Patient(String firstName, String lastName, int age) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.clinicalNeedLevel = 0;
    }

    /** Create a Patient object given all info */
    Patient(String firstName, String lastName, int age, int clinicalNeedLevel) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.clinicalNeedLevel = clinicalNeedLevel;
    }

    /** Compares two patient objects based off of clinical need level */
    @Override
    public int compareTo(Patient other) {
        return this.clinicalNeedLevel - other.clinicalNeedLevel;
    }

    /** Creates a string describing the patient */
    @Override
    public String toString() {
        return firstName + " " +  lastName + "\n\tAge: " + age + "\n\tClinical Need Level: " + clinicalNeedLevel + "\n";
    }



}