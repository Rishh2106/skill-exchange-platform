export interface Skill {
  id: number;
  name: string;
  category?: string;
  description?: string;
}

export interface SkillRequest {
  name: string;
  category?: string;
  description?: string;
}