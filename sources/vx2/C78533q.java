package vx2;

import aw3.C5608k;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p699wb.ChatWindowUIQuery;
import uz2.AbstractC76863d;

/* compiled from: ChatModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\b\u0010\tR \u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u000e8\u0006¢\u0006\f\n\u0004\b\b\u0010\u000f\u001a\u0004\b\u000b\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lvx2/q;", "", "<init>", "()V", "Luz2/d;", "Lwb/f$f;", "value", "", "b", "(Luz2/d;)V", "Law3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "mutableChatWindowUIQueryData", "Law3/s0;", "Law3/s0;", "()Law3/s0;", "chatWindowUIQueryData", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vx2.q */
/* loaded from: classes2.dex */
public final class C78533q {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<AbstractC76863d<ChatWindowUIQuery.Data>> mutableChatWindowUIQueryData;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5625s0<AbstractC76863d<ChatWindowUIQuery.Data>> chatWindowUIQueryData;

    public C78533q() {
        InterfaceC5597e0<AbstractC76863d<ChatWindowUIQuery.Data>> interfaceC5597e0M25784a = C5629u0.m25784a(new AbstractC76863d.Loading(null, null, 2, null));
        this.mutableChatWindowUIQueryData = interfaceC5597e0M25784a;
        this.chatWindowUIQueryData = C5608k.m25678b(interfaceC5597e0M25784a);
    }

    @NotNull
    /* renamed from: a */
    public final InterfaceC5625s0<AbstractC76863d<ChatWindowUIQuery.Data>> m246602a() {
        return this.chatWindowUIQueryData;
    }

    /* renamed from: b */
    public final void m246603b(@NotNull AbstractC76863d<ChatWindowUIQuery.Data> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.mutableChatWindowUIQueryData.setValue(value);
    }
}
