/** Interface: anything that can calculate a parking fee. */
public interface Payable {
    double calculateFee(int hours);
}
