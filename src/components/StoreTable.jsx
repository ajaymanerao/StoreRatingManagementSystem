import {
  Table,
  TableBody,
  TableCell,
  TableHead,
  TableRow
} from "@mui/material";

export default function StoreTable(
  { stores }
) {

  return (
    <Table>

      <TableHead>
        <TableRow>

          <TableCell>
            Store Name
          </TableCell>

          <TableCell>
            Address
          </TableCell>

        </TableRow>
      </TableHead>

      <TableBody>

        {stores.map((s) => (

          <TableRow key={s.id}>

            <TableCell>
              {s.name}
            </TableCell>

            <TableCell>
              {s.address}
            </TableCell>

          </TableRow>

        ))}

      </TableBody>

    </Table>
  );
}