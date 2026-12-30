/** Simulation minimale du module « cc » pour les tests. Servicegiciel Inc, Sylvose Allogo, 2026-12-29, 1.0.0
 *
 * Simulation du module Cocos « cc ».
 * Fonctionnalités détaillées :
 * - Nœuds, composants, sons, évènements et stockage simulés
 */
const Ecouteurs = () => {
    const Table = {};
    return {
        on(Nom, Action, Cible) {
            (Table[Nom] ||= []).push(Action.bind(Cible));
        },
        off() {},
        emettre(Nom) {
            (Table[Nom] || []).forEach((a) => a());
        },
    };
};
export class Node {
    static EventType = { TOUCH_END: 'touche' };
    children = [];
    components = [];
    events = Ecouteurs();
    isValid = true;
    addChild(Enfant) {
        this.children.push(Enfant);
        Enfant.parent = this;
    }
    addComponent(Type) {
        const c = new Type();
        c.node = this;
        this.components.push(c);
        c.onLoad?.();
        return c;
    }
    getComponent(Type) {
        return this.components.find((c) => c instanceof Type);
    }
    setPosition() {}
    on(Nom, Action) {
        this.events.on(Nom, Action);
    }
    destroy() {
        this.parent.children = this.parent.children.filter((e) => e !== this);
    }
}
export class Component {
    isValid = true;
    taches = [];
    scheduleOnce(Action) {
        this.taches.push(Action);
    }
    unschedule(Action) {
        this.taches = this.taches.filter((a) => a !== Action);
    }
    executer() {
        this.taches.splice(0).forEach((a) => a.call(this));
    }
}
export class UITransform {
    setContentSize() {}
}
export class Graphics {
    roundRect() {}
    circle() {}
    fill() {}
    stroke() {}
}
export class Label {}
export class AudioClip {
    constructor(Nom) {
        this.nom = Nom;
    }
}
export class AudioSource {
    joues = [];
    playOneShot(Son) {
        this.joues.push(Son.nom);
    }
}
export class Color {
    fromHEX() {
        return this;
    }
}
export const Layers = { Enum: { UI_2D: 1 } };
export const resources = {
    load(Chemin, Type, Fin) {
        Fin(null, new AudioClip(Chemin.split('/')[1]));
    },
};
export const view = { ...Ecouteurs(), getVisibleSize: () => ({ width: 720, height: 1280 }) };
export const game = Ecouteurs();
export const Game = { EVENT_HIDE: 'cache', EVENT_SHOW: 'affiche' };
export const director = { ...Ecouteurs(), getScene: () => null };
export const Director = { EVENT_AFTER_SCENE_LAUNCH: 'scene' };
export const _decorator = { ccclass: () => (Classe) => Classe };
const Memoire = new Map();
export const sys = {
    localStorage: { getItem: (k) => Memoire.get(k) ?? null, setItem: (k, v) => Memoire.set(k, v) },
};
