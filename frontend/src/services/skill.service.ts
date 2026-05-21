import { Skill, SkillRequest } from '../types/skill.types';

const API_URL = import.meta.env.VITE_API_URL || 'http://localhost:8080/api';

export class SkillService {
  static async getAllSkills(): Promise<Skill[]> {
    const response = await fetch(`${API_URL}/skills`, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'Failed to fetch skills');
    }

    return response.json();
  }

  static async getSkillById(id: number): Promise<Skill> {
    const response = await fetch(`${API_URL}/skills/${id}`, {
      method: 'GET',
      headers: {
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || `Failed to fetch skill with id ${id}`);
    }

    return response.json();
  }

  static async createSkill(skill: SkillRequest): Promise<Skill> {
    const response = await fetch(`${API_URL}/skills`, {
      method: 'POST',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(skill),
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || 'Failed to create skill');
    }

    return response.json();
  }

  static async updateSkill(id: number, skill: SkillRequest): Promise<Skill> {
    const response = await fetch(`${API_URL}/skills/${id}`, {
      method: 'PUT',
      headers: {
        'Content-Type': 'application/json',
      },
      body: JSON.stringify(skill),
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || `Failed to update skill with id ${id}`);
    }

    return response.json();
  }

  static async deleteSkill(id: number): Promise<void> {
    const response = await fetch(`${API_URL}/skills/${id}`, {
      method: 'DELETE',
      headers: {
        'Content-Type': 'application/json',
      },
    });

    if (!response.ok) {
      const error = await response.text();
      throw new Error(error || `Failed to delete skill with id ${id}`);
    }
  }
}