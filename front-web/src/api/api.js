import axios from 'axios';

const apiClient = axios.create({
  baseURL: 'http://localhost:8080',
  timeout: 10000,
  validateStatus: function (status) {
    return status >=200 && status < 500;
  },
});

export async function getEmpresas(){
    try{
        const response = await apiClient.get('/apis/empresas');
        if(response.status != 200){
            throw new Error(`Erro na requisição: ${response.status}`);
        }
        return response.data;
    }catch(error){
        console.error("Erro ao buscar empresas:", error);
        return [];
    }
}

export async function getCargos(){
    try{
        const response = await apiClient.get('/apis/cargos');
        if(response.status != 200){
            throw new Error(`Erro na requisição: ${response.status}`);
        }
        return response.data;
    }catch(error){
        console.error("Erro ao buscar cargos:", error);
        return [];
    }
}

export async function getVagas(){
    try{
        const response = await apiClient.get('/apis/vagas');
        if(response.status != 200){
            throw new Error(`Erro na requisição: ${response.status}`);
        }
        return response.data;
    }catch(error){
        console.error("Erro ao buscar vagas:", error);
        return [];
    }
}

export async function createVaga(vagaData){
    try{
        vagaData.cargo = vagaData.cargo.nome
        return await apiClient.post('/apis/vagas', vagaData);
    }catch(error){
        console.error("Erro ao criar vaga:", error);
        return null;
    }
}

export async function updateVaga(vagaData){
    try{
        vagaData.cargo = vagaData.cargo.nome
        return await apiClient.put(`/apis/vagas`, vagaData);
    }catch(error){
        console.error("Erro ao atualizar vaga:", error);
        return null;
    }
}

export async function deleteVaga(vaga){
    try{
        const response = await apiClient.delete(`/apis/vagas/${vaga.registro}`);
        if(!response.status == 204){
            return null;
        }
        return response;
    }catch(error){
        console.error("Erro ao deletar vaga:", error);
        return null;
    }
}
