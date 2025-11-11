import Head from 'next/head';
import Image from 'next/image';
import Link from 'next/link';
import styles from '@/styles/Home.module.css';

export default function Home() {
  return (
    <>
      <Head>
        <title>Vagas Online - Sistema de Gerenciamento</title>
        <meta name="description" content="Plataforma de gerenciamento de vagas de emprego" />
        <meta name="viewport" content="width=device-width, initial-scale=1" />
      </Head>

      <main className={styles.container}>
        {/* Hero Section */}
        <section className={styles.hero}>
          <div className={styles.heroContent}>
            <div className={styles.textContent}>
              <h1 className={styles.title}>
                Sistema de <br />
                <span className={styles.highlight}>Gerenciamento de Vagas</span>
              </h1>
              <p className={styles.subtitle}>
                Gerencie todas as vagas de emprego da sua empresa em um só lugar.
                Controle, organize e administre oportunidades de forma simples e eficiente!
              </p>
              <Link href="/vagas" className={styles.ctaButton}>
                Gerenciar Vagas
                <svg className={styles.arrow} width="20" height="20" viewBox="0 0 20 20" fill="none">
                  <path d="M7.5 15L12.5 10L7.5 5" stroke="currentColor" strokeWidth="2" strokeLinecap="round" strokeLinejoin="round"/>
                </svg>
              </Link>
            </div>
            <div className={styles.imageContent}>
              <Image 
                src="/undraw_mobile-marketing_7x7m.svg" 
                alt="Mobile Marketing" 
                width={500} 
                height={500}
                priority
              />
            </div>
          </div>
        </section>

        {/* Features Section */}
        <section className={styles.features}>
          <h2 className={styles.featuresTitle}>Recursos do Sistema</h2>
          <div className={styles.featuresGrid}>
            <div className={styles.featureCard}>
              <div className={styles.iconWrapper}>
                <Image 
                  src="/undraw_programming_j1zw.svg" 
                  alt="Programação" 
                  width={120} 
                  height={120}
                />
              </div>
              <h3>Controle Total</h3>
              <p>Gerencie todas as vagas cadastradas com interface intuitiva e moderna</p>
            </div>

            <div className={styles.featureCard}>
              <div className={styles.iconWrapper}>
                <Image 
                  src="/undraw_mcp-server_7kvc.svg" 
                  alt="Servidor" 
                  width={120} 
                  height={120}
                />
              </div>
              <h3>Atualização Rápida</h3>
              <p>Edite, adicione ou remova vagas em tempo real de forma ágil</p>
            </div>

            <div className={styles.featureCard}>
              <div className={styles.iconWrapper}>
                <Image 
                  src="/undraw_mobile-marketing_7x7m.svg" 
                  alt="Mobile" 
                  width={120} 
                  height={120}
                />
              </div>
              <h3>Acesso Universal</h3>
              <p>Administre suas vagas de qualquer lugar, a qualquer hora</p>
            </div>
          </div>
        </section>

        {/* CTA Section */}
        <section className={styles.ctaSection}>
          <div className={styles.ctaBox}>
            <h2>Pronto para organizar suas vagas?</h2>
            <p>Acesse o sistema agora e comece a gerenciar suas oportunidades de emprego!</p>
            <Link href="/vagas" className={styles.ctaButtonSecondary}>
              Acessar Sistema
            </Link>
          </div>
        </section>
      </main>
    </>
  );
}
