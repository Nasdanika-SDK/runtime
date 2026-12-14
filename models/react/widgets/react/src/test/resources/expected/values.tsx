export function Values() {
  return (
    <>
      <ul>
        <li>{"{balance} < 0 & <b>overdue</b>"}</li>
        <li><span dangerouslySetInnerHTML={{ __html: "<b>bold</b>" }} /></li>
        <li><a href="statements.html">Statements</a></li>
        <li><span>Pay</span></li>
      </ul>
    </>
  );
}
