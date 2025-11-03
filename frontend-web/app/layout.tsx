export const metadata = {
  title: 'FeiraVerde - Marketplace Rural',
  description: 'Conectando produtores rurais e consumidores',
}

export default function RootLayout({
  children,
}: {
  children: React.ReactNode
}) {
  return (
    <html lang="pt-BR">
      <body>{children}</body>
    </html>
  )
}
