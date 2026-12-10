package hashtables;

/**
 * Represents the three possible states of a slot in a closed hash table.
 * 
 * This enum is used to implement lazy deletion in closed hash tables, allowing
 * removed elements to be marked as deleted without breaking probe sequences.
 * 
 * The three states are: - EMPTY: The slot has never been used - VALID: The slot
 * contains a valid element - DELETED: The slot previously contained an element
 * that was removed
 */
public enum Status {
	/**
	 * Indicates the slot has never been used. This is the initial state of all
	 * slots in a new hash table.
	 */
	EMPTY,

	/**
	 * Indicates the slot contains a valid element. The element can be searched for
	 * and retrieved.
	 */
	VALID,

	/**
	 * Indicates the slot previously contained an element that was removed. This
	 * state preserves probe sequences for collision resolution. Deleted slots can
	 * be reused for new insertions.
	 */
	DELETED;

	/**
	 * Returns a single-character representation of the status. Useful for compact
	 * string representations of hash table contents.
	 * 
	 * @return "E" for EMPTY, "V" for VALID, "D" for DELETED, or "?" for unknown
	 */
	public String getStatusInitial() {
		switch (this) {
		case EMPTY:
			return "E";
		case VALID:
			return "V";
		case DELETED:
			return "D";
		default:
			return "?";
		}
	}
}
