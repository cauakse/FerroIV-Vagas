import { useState, useEffect } from "react";
import Head from "next/head";
import styles from "@/styles/Vagas.module.css";
import Toast from "@/components/Toast";
import {
  getEmpresas,
  getCargos,
  getVagas,
  createVaga,
  updateVaga,
  deleteVaga,
} from "@/api/api";

export default function Vagas() {
  const [vagas, setVagas] = useState([]);
  const [empresas, setEmpresas] = useState([]);
  const [cargos, setCargos] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [showDeleteModal, setShowDeleteModal] = useState(false);
  const [modalMode, setModalMode] = useState("create"); // 'create' or 'edit'
  const [currentVaga, setCurrentVaga] = useState(null);
  const [vagaToDelete, setVagaToDelete] = useState(null);

  const [formData, setFormData] = useState({
    registro: "",
    empresa: null,
    cargo: null,
    cidade: "",
    estado: "SP",
    pre_requisitos: "",
    formacao: "",
    conhecimentos_requeridos: "",
    regime: "CLT",
    jornada_trabalho: "",
    remuneracao: "",
  });

  const [selectedEmpresaIndex, setSelectedEmpresaIndex] = useState("");
  const [selectedCargoIndex, setSelectedCargoIndex] = useState("");

  const [toast, setToast] = useState(null);

  useEffect(() => {
    async function fetchEmpresas() {
      const response = await getEmpresas();
      setEmpresas(response);
    }
    fetchEmpresas();
  }, []);

  useEffect(() => {
    async function fetchCargos() {
      const response = await getCargos();
      setCargos(response);
    }
    fetchCargos();
  }, []);

  useEffect(() => {
    async function fetchVagas() {
      const response = await getVagas();
      setVagas(response);
    }
    fetchVagas();
  }, []);

  const handleInputChange = (e) => {
    const { name, value } = e.target;
    
    // Se for seleção de empresa ou cargo, armazenar o objeto completo usando índice
    if (name === "empresa") {
      setSelectedEmpresaIndex(value); // Atualiza o índice selecionado
      if (value === "") {
        setFormData((prev) => ({
          ...prev,
          empresa: null,
        }));
      } else {
        // Usa o índice do array para buscar a empresa
        const index = parseInt(value);
        const empresaSelecionada = empresas[index];
        setFormData((prev) => ({
          ...prev,
          empresa: empresaSelecionada || null,
        }));
      }
    } else if (name === "cargo") {
      setSelectedCargoIndex(value); // Atualiza o índice selecionado
      if (value === "") {
        setFormData((prev) => ({
          ...prev,
          cargo: null,
        }));
      } else {
        // Usa o índice do array para buscar o cargo
        const index = parseInt(value);
        const cargoSelecionado = cargos[index];
        setFormData((prev) => ({
          ...prev,
          cargo: cargoSelecionado || null,
        }));
      }
    } else {
      setFormData((prev) => ({
        ...prev,
        [name]: value,
      }));
    }
  };

  const openCreateModal = () => {
    setModalMode("create");
    setSelectedEmpresaIndex(""); // Reseta os índices
    setSelectedCargoIndex("");
    setFormData({
      registro: "",
      empresa: null,
      cargo: null,
      cidade: "",
      estado: "SP",
      pre_requisitos: "",
      formacao: "",
      conhecimentos_requeridos: "",
      regime: "CLT",
      jornada_trabalho: "",
      remuneracao: "",
    });
    setShowModal(true);
  };

  const openEditModal = (vaga) => {
    setModalMode("edit");
    setCurrentVaga(vaga);
     
    // Busca cargo pelo nome (campo único)
    const cargoIdx = cargos.findIndex(c => {
      if (vaga.cargo?.nome) {
        return c.nome === vaga.cargo.nome;
      } else if (typeof vaga.cargo === 'string') {
        return c.nome === vaga.cargo;
      }
      return false;
    });
    const cargoObj = cargoIdx >= 0 ? cargos[cargoIdx] : (vaga.cargo || null);
    
    const empresaIdx = empresas.findIndex(e => {
      
      // Tenta por nome_fantasia
      if (vaga.empresa?.nome_fantasia) {
        return e.nome_fantasia === vaga.empresa.nome_fantasia;
      }
      // Tenta se vaga.empresa é string
      else if (typeof vaga.empresa === 'string') {
        return e.nome_fantasia === vaga.empresa;
      }
      // Tenta por _id
      else if (vaga.empresa?._id) {
        return JSON.stringify(e._id) === JSON.stringify(vaga.empresa._id);
      }
      return false;
    });
    const empresaObj = empresaIdx >= 0 ? empresas[empresaIdx] : (vaga.empresa || null);
    setSelectedEmpresaIndex(empresaIdx >= 0 ? empresaIdx : "");
    setSelectedCargoIndex(cargoIdx >= 0 ? cargoIdx : "");
    
    setFormData({
      registro: vaga.registro,
      empresa: empresaObj,
      cargo: cargoObj,
      cidade: vaga.cidade,
      estado: vaga.estado,
      pre_requisitos: vaga.pre_requisitos,
      formacao: vaga.formacao,
      conhecimentos_requeridos: vaga.conhecimentos_requeridos,
      regime: vaga.regime,
      jornada_trabalho: vaga.jornada_trabalho,
      remuneracao: vaga.remuneracao,
    });
    setShowModal(true);
  };

  const openDeleteModal = (vaga) => {
    setVagaToDelete(vaga);
    setShowDeleteModal(true);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    if (modalMode === "create") {
      //se der certo criar no back, mostra na tela a nova vaga
      const response = await createVaga(formData);
      if (!response || response.status != 201) {
        setToast({ message: "Erro ao criar vaga. Tente novamente.", type: "error" });
      } else {
        setVagas((prev) => [...prev, response.data]);
        setToast({ message: "Vaga criada com sucesso!", type: "success" });
      }
    } else {
      const response = await updateVaga(formData);
      if (!response || response.status != 200) {
        setToast({ message: "Erro ao atualizar vaga. Tente novamente.", type: "error" });
      } else {
        setVagas((prev) =>
          prev.map((v) => (v.registro === currentVaga.registro ? { ...v, ...formData } : v))
        );
        setToast({ message: "Vaga atualizada com sucesso!", type: "success" });
      }
    }

    setShowModal(false);
  };

  const handleDelete = async () => {
    const reponse = await deleteVaga(vagaToDelete);
    if (!reponse) {
      setToast({ message: "Erro ao excluir vaga. Tente novamente.", type: "error" });
    }else{
      setVagas((prev) => prev.filter((v) => v.registro !== vagaToDelete.registro));
      setToast({ message: "Vaga excluída com sucesso!", type: "success" });
    }

    setShowDeleteModal(false);
    setVagaToDelete(null);
  };

  return (
    <>
      <Head>
        <title>Gerenciamento de Vagas</title>
        <meta name="description" content="Gerencie suas vagas de emprego" />
      </Head>

      <main className={styles.container}>
        <div className={styles.header}>
          <h1 className={styles.title}>Gerenciamento de Vagas</h1>
          <button className={styles.btnCreate} onClick={openCreateModal}>
            <svg width="20" height="20" viewBox="0 0 20 20" fill="none">
              <path
                d="M10 4V16M4 10H16"
                stroke="currentColor"
                strokeWidth="2"
                strokeLinecap="round"
              />
            </svg>
            Nova Vaga
          </button>
        </div>

        <div className={styles.vagasList}>
          {vagas.length === 0 ? (
            <div className={styles.emptyState}>
              <p>Nenhuma vaga cadastrada ainda.</p>
              <button
                className={styles.btnCreateEmpty}
                onClick={openCreateModal}
              >
                Criar primeira vaga
              </button>
            </div>
          ) : (
            vagas.map((vaga) => (
              <div key={vaga.id} className={styles.vagaCard}>
                <div className={styles.vagaHeader}>
                  <div>
                    <h3>
                      {vaga.cargo?.nome ||
                        vaga.cargo ||
                        "Cargo não especificado"}
                    </h3>
                    <p className={styles.empresa}>
                      {vaga.empresa?.nome_fantasia ||
                        vaga.empresa ||
                        "Empresa não especificada"}
                    </p>
                  </div>
                  <span className={styles.registro}>{vaga.registro}</span>
                </div>

                <div className={styles.vagaInfo}>
                  <div className={styles.infoRow}>
                    <span className={styles.label}>Localização:</span>
                    <span>
                      {vaga.cidade} - {vaga.estado}
                    </span>
                  </div>
                  <div className={styles.infoRow}>
                    <span className={styles.label}>Regime:</span>
                    <span>{vaga.regime}</span>
                  </div>
                  <div className={styles.infoRow}>
                    <span className={styles.label}>Jornada:</span>
                    <span>{vaga.jornada_trabalho}</span>
                  </div>
                  <div className={styles.infoRow}>
                    <span className={styles.label}>Remuneração:</span>
                    <span className={styles.remuneracao}>
                      {vaga.remuneracao}
                    </span>
                  </div>
                  <div className={styles.infoRow}>
                    <span className={styles.label}>Formação:</span>
                    <span>{vaga.formacao}</span>
                  </div>
                  <div className={styles.infoRow}>
                    <span className={styles.label}>Conhecimentos:</span>
                    <span>{vaga.conhecimentos_requeridos}</span>
                  </div>
                </div>

                <div className={styles.vagaActions}>
                  <button
                    className={styles.btnEdit}
                    onClick={() => openEditModal(vaga)}
                  >
                    <svg width="16" height="16" viewBox="0 0 16 16" fill="none">
                      <path
                        d="M11.333 2.00004C11.5081 1.82494 11.716 1.68605 11.9447 1.59129C12.1735 1.49653 12.4187 1.44775 12.6663 1.44775C12.914 1.44775 13.1592 1.49653 13.3879 1.59129C13.6167 1.68605 13.8246 1.82494 13.9997 2.00004C14.1748 2.17513 14.3137 2.383 14.4084 2.61178C14.5032 2.84055 14.552 3.08575 14.552 3.33337C14.552 3.58099 14.5032 3.82619 14.4084 4.05497C14.3137 4.28374 14.1748 4.49161 13.9997 4.66671L5.33301 13.3334L1.66634 14.3334L2.66634 10.6667L11.333 2.00004Z"
                        stroke="currentColor"
                        strokeWidth="1.5"
                        strokeLinecap="round"
                        strokeLinejoin="round"
                      />
                    </svg>
                    Editar
                  </button>
                  <button
                    className={styles.btnDelete}
                    onClick={() => openDeleteModal(vaga)}
                  >
                    <svg width="16" height="16" viewBox="0 0 16 16" fill="none">
                      <path
                        d="M2 4H3.33333H14"
                        stroke="currentColor"
                        strokeWidth="1.5"
                        strokeLinecap="round"
                        strokeLinejoin="round"
                      />
                      <path
                        d="M5.33301 4.00004V2.66671C5.33301 2.31309 5.47348 1.97395 5.72353 1.7239C5.97358 1.47385 6.31272 1.33337 6.66634 1.33337H9.33301C9.68663 1.33337 10.0258 1.47385 10.2758 1.7239C10.5259 1.97395 10.6663 2.31309 10.6663 2.66671V4.00004M12.6663 4.00004V13.3334C12.6663 13.687 12.5259 14.0261 12.2758 14.2762C12.0258 14.5262 11.6866 14.6667 11.333 14.6667H4.66634C4.31272 14.6667 3.97358 14.5262 3.72353 14.2762C3.47348 14.0261 3.33301 13.687 3.33301 13.3334V4.00004H12.6663Z"
                        stroke="currentColor"
                        strokeWidth="1.5"
                        strokeLinecap="round"
                        strokeLinejoin="round"
                      />
                    </svg>
                    Excluir
                  </button>
                </div>
              </div>
            ))
          )}
        </div>

        {/* Modal de Criar/Editar */}
        {showModal && (
          <div
            className={styles.modalOverlay}
            onClick={() => setShowModal(false)}
          >
            <div className={styles.modal} onClick={(e) => e.stopPropagation()}>
              <div className={styles.modalHeader}>
                <h2>{modalMode === "create" ? "Nova Vaga" : "Editar Vaga"}</h2>
                <button
                  className={styles.btnClose}
                  onClick={() => setShowModal(false)}
                >
                  <svg width="24" height="24" viewBox="0 0 24 24" fill="none">
                    <path
                      d="M18 6L6 18M6 6L18 18"
                      stroke="currentColor"
                      strokeWidth="2"
                      strokeLinecap="round"
                    />
                  </svg>
                </button>
              </div>

              <form onSubmit={handleSubmit} className={styles.form}>
                <div className={styles.formGrid}>
                  <div className={styles.formGroup}>
                    <label>Registro *</label>
                    <input
                      type="text"
                      name="registro"
                      disabled={modalMode === "edit"}
                      value={formData.registro}
                      onChange={handleInputChange}
                      required
                      placeholder="Ex: REG001"
                    />
                  </div>

                  <div className={styles.formGroup}>
                    <label>Empresa *</label>
                    <select
                      name="empresa"
                      value={selectedEmpresaIndex}
                      onChange={handleInputChange}
                      required
                    >
                      <option value="">Selecione uma empresa</option>
                      {empresas && empresas.length > 0 && empresas.map((empresa, index) => (
                        <option key={`empresa-${index}`} value={index}>
                          {empresa.nome_fantasia}
                        </option>
                      ))}
                    </select>
                  </div>

                  <div className={styles.formGroup}>
                    <label>Cargo *</label>
                    <select
                      name="cargo"
                      value={selectedCargoIndex}
                      onChange={handleInputChange}
                      required
                    >
                      <option value="">Selecione um cargo</option>
                      {cargos && cargos.length > 0 && cargos.map((cargo, index) => (
                        <option key={`cargo-${index}`} value={index}>
                          {cargo.nome}
                        </option>
                      ))}
                    </select>
                  </div>

                  <div className={styles.formGroup}>
                    <label>Cidade *</label>
                    <input
                      type="text"
                      name="cidade"
                      value={formData.cidade}
                      onChange={handleInputChange}
                      required
                      placeholder="Ex: São Paulo"
                    />
                  </div>

                  <div className={styles.formGroup}>
                    <label>Estado *</label>
                    <input
                      type="text"
                      name="estado"
                      value={formData.estado}
                      onChange={handleInputChange}
                      required
                      placeholder="Ex: SP"
                      maxLength="2"
                    />
                  </div>

                  <div className={styles.formGroup}>
                    <label>Regime *</label>
                    <select
                      name="regime"
                      value={formData.regime}
                      onChange={handleInputChange}
                      required
                    >
                      <option value="CLT">CLT</option>
                      <option value="PJ">PJ</option>
                      <option value="Estágio">Estágio</option>
                      <option value="Temporário">Temporário</option>
                    </select>
                  </div>

                  <div className={styles.formGroup}>
                    <label>Jornada de Trabalho *</label>
                    <input
                      type="text"
                      name="jornada_trabalho"
                      value={formData.jornada_trabalho}
                      onChange={handleInputChange}
                      required
                      placeholder="Ex: 40 horas semanais"
                    />
                  </div>

                  <div className={styles.formGroup}>
                    <label>Remuneração *</label>
                    <input
                      type="text"
                      name="remuneracao"
                      value={formData.remuneracao}
                      onChange={handleInputChange}
                      required
                      placeholder="Ex: R$ 8.000,00"
                    />
                  </div>

                  <div className={styles.formGroupFull}>
                    <label>Formação *</label>
                    <input
                      type="text"
                      name="formacao"
                      value={formData.formacao}
                      onChange={handleInputChange}
                      required
                      placeholder="Ex: Superior Completo em Ciência da Computação"
                    />
                  </div>

                  <div className={styles.formGroupFull}>
                    <label>Pré-requisitos *</label>
                    <textarea
                      name="pre_requisitos"
                      value={formData.pre_requisitos}
                      onChange={handleInputChange}
                      required
                      rows="3"
                      placeholder="Ex: Experiência em desenvolvimento ágil"
                    />
                  </div>

                  <div className={styles.formGroupFull}>
                    <label>Conhecimentos Requeridos *</label>
                    <textarea
                      name="conhecimentos_requeridos"
                      value={formData.conhecimentos_requeridos}
                      onChange={handleInputChange}
                      required
                      rows="3"
                      placeholder="Ex: JavaScript, Node.js, React"
                    />
                  </div>
                </div>

                <div className={styles.modalActions}>
                  <button
                    type="button"
                    className={styles.btnCancel}
                    onClick={() => setShowModal(false)}
                  >
                    Cancelar
                  </button>
                  <button type="submit" className={styles.btnSubmit}>
                    {modalMode === "create"
                      ? "Criar Vaga"
                      : "Salvar Alterações"}
                  </button>
                </div>
              </form>
            </div>
          </div>
        )}

        {/* Modal de Confirmação de Exclusão */}
        {showDeleteModal && (
          <div
            className={styles.modalOverlay}
            onClick={() => setShowDeleteModal(false)}
          >
            <div
              className={styles.modalDelete}
              onClick={(e) => e.stopPropagation()}
            >
              <div className={styles.deleteIcon}>
                <svg width="48" height="48" viewBox="0 0 48 48" fill="none">
                  <path
                    d="M6 12H9.33333H42"
                    stroke="#EF4444"
                    strokeWidth="3"
                    strokeLinecap="round"
                    strokeLinejoin="round"
                  />
                  <path
                    d="M16 12V8.66667C16 7.95942 16.281 7.28115 16.7811 6.78105C17.2812 6.28095 17.9594 6 18.6667 6H29.3333C30.0406 6 30.7189 6.28095 31.219 6.78105C31.719 7.28115 32 7.95942 32 8.66667V12M38 12V39.3333C38 40.0406 37.719 40.7189 37.219 41.219C36.7189 41.719 36.0406 42 35.3333 42H12.6667C11.9594 42 11.2812 41.719 10.7811 41.219C10.281 40.7189 10 40.0406 10 39.3333V12H38Z"
                    stroke="#EF4444"
                    strokeWidth="3"
                    strokeLinecap="round"
                    strokeLinejoin="round"
                  />
                </svg>
              </div>
              <h2>Confirmar Exclusão</h2>
              <p>
                Tem certeza que deseja excluir a vaga{" "}
                <strong>{vagaToDelete?.cargo?.nome}</strong> da empresa{" "}
                <strong>{vagaToDelete?.empresa?.nome_fantasia}</strong>?
              </p>
              <p className={styles.warning}>Esta ação não pode ser desfeita.</p>

              <div className={styles.deleteActions}>
                <button
                  className={styles.btnCancelDelete}
                  onClick={() => setShowDeleteModal(false)}
                >
                  Cancelar
                </button>
                <button
                  className={styles.btnConfirmDelete}
                  onClick={handleDelete}
                >
                  Sim, Excluir
                </button>
              </div>
            </div>
          </div>
        )}

        {/* Toast de Notificação */}
        {toast && (
          <Toast
            message={toast.message}
            type={toast.type}
            onClose={() => setToast(null)}
          />
        )}
      </main>
    </>
  );
}
