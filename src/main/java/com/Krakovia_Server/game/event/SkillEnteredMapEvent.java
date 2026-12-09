package com.Krakovia_Server.game.event;

import com.Krakovia_Server.game.Skill;
import com.Krakovia_Server.game.map.WordMap;

public class SkillEnteredMapEvent implements MapEvent {
    private final Skill SKILL;

    public SkillEnteredMapEvent(Skill skill) {
        this.SKILL = skill;
    }

    @Override
    public void execute(WordMap wordMap) {
        wordMap.addSkill(SKILL);
    }
}
