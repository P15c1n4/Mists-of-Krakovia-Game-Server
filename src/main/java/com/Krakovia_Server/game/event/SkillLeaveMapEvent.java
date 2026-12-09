package com.Krakovia_Server.game.event;

import com.Krakovia_Server.game.map.WordMap;

public class SkillLeaveMapEvent implements MapEvent {
    private final long SKILL_ID;

    public SkillLeaveMapEvent(long skillId) {
        this.SKILL_ID = skillId;
    }

    @Override
    public void execute(WordMap wordMap) {
        wordMap.removeSkillById(SKILL_ID);
    }
}
