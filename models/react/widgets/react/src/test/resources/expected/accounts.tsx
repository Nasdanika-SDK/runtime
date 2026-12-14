export function Accounts() {
  return (
    <>
      <section>
        <h1>Accounts</h1>
        <table>
          <thead>
            <tr>
              <th scope="col" style={{ width: "43%" }}>Account</th>
              <th scope="col" style={{ width: "29%" }}>Balance</th>
              <th scope="col" style={{ width: "29%" }}>Status</th>
            </tr>
          </thead>
          <tbody>
            <tr>
              <td>Checking</td>
              <td>1,200.00</td>
              <td><strong data-variant="success">open</strong></td>
            </tr>
            <tr>
              <td>Savings</td>
              <td>15,000.00</td>
              <td><strong data-variant="success">open</strong></td>
            </tr>
            <tr>
              <td>Card</td>
              <td>-320.00</td>
              <td><strong data-variant="danger">overdue</strong></td>
            </tr>
          </tbody>
        </table>
      </section>
    </>
  );
}
