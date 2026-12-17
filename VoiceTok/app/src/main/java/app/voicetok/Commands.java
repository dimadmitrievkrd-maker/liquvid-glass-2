package app.voicetok;

import java.util.Locale;

/** Exact phrases only: never interpret a sentence from a video as an instruction. */
public final class Commands {
    public enum Action { NEXT, PREVIOUS, LIKE, FOLLOW, REPOST, CONFIRM, CANCEL, STOP, NONE }

    public static Action parse(String input) {
        String text = input.toLowerCase(Locale.ROOT).replace('ё', 'е')
                .replaceAll("[^\\p{L}\\p{N} ]", " ").trim().replaceAll("\\s+", " ");
        if (text.startsWith("тикток ")) text = text.substring(7).trim();
        else if (text.startsWith("тик ток ")) text = text.substring(8).trim();
        switch (text) {
            case "следующее": case "дальше": case "следующий": return Action.NEXT;
            case "предыдущее": case "назад": return Action.PREVIOUS;
            case "лайк": case "нравится": return Action.LIKE;
            case "подписка": case "подпишись": case "подписаться": return Action.FOLLOW;
            case "репост": return Action.REPOST;
            case "подтверждаю": return Action.CONFIRM;
            case "отмена": return Action.CANCEL;
            case "стоп": case "выключись": return Action.STOP;
            default: return Action.NONE;
        }
    }

    private Commands() {}
}
