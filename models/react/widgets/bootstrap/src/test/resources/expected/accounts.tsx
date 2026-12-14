import { Card, Table, Badge } from "react-bootstrap";

export function Accounts() {
  return (
    <>
      <Card className="mb-3">
        <Card.Header className="h5" as="h1">Accounts</Card.Header>
        <Card.Body>
          <Table>
            <thead>
              <tr>
                <th scope="col" style={{ width: "43%" }}>Account</th>
                <th scope="col" style={{ width: "29%" }}>Balance</th>
                <th scope="col" style={{ width: "29%" }}>Status</th>
              </tr>
            </thead>
            <tbody>
              <tr><td>Checking</td><td>1,200.00</td><td><Badge bg="success">open</Badge></td></tr>
              <tr><td>Savings</td><td>15,000.00</td><td><Badge bg="success">open</Badge></td></tr>
              <tr><td>Card</td><td>-320.00</td><td><Badge bg="danger">overdue</Badge></td></tr>
            </tbody>
          </Table>
        </Card.Body>
      </Card>
    </>
  );
}
