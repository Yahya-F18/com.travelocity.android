package qx2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.vacsdk.vacwebsocket.model.CPCEEvent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import px2.C61540c;
import vx2.EnumC78504b0;

/* compiled from: EventHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a-\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lpx2/c;", "Lcom/vacsdk/vacwebsocket/model/CPCEEvent;", "event", "", "currentAuthor", "activeConversationId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lpx2/c;Lcom/vacsdk/vacwebsocket/model/CPCEEvent;Ljava/lang/String;Ljava/lang/String;)V", "virtual-agent_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qx2.b */
/* loaded from: classes2.dex */
public final class C63360b {
    /* renamed from: a */
    public static final void m197040a(@NotNull C61540c c61540c, @NotNull CPCEEvent event, String str, String str2) {
        Intrinsics.checkNotNullParameter(c61540c, "<this>");
        Intrinsics.checkNotNullParameter(event, "event");
        String trigger = event.getTrigger();
        if (Intrinsics.m123810e(trigger, EnumC78504b0.f321620e.getEvent())) {
            C63368j.m197055h(c61540c, event);
            return;
        }
        if (Intrinsics.m123810e(trigger, EnumC78504b0.f321621f.getEvent())) {
            C63361c.m197043c(c61540c, event, str, str2);
        } else if (Intrinsics.m123810e(trigger, EnumC78504b0.f321622g.getEvent())) {
            C63362d.m197047a(c61540c, event);
        } else if (Intrinsics.m123810e(trigger, EnumC78504b0.f321623h.getEvent())) {
            C63359a.m197039a(c61540c, event);
        }
    }
}
