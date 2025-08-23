package d23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: SharedUIProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Ln0/u1;", "Ld23/c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "()Ln0/u1;", "LocalSharedUICompositionLocal", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d23.d */
/* loaded from: classes3.dex */
public final class C21202d {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC21201c> f73076a = C53482q.m167588d(null, a.f73077d, 1, null);

    /* compiled from: SharedUIProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Ld23/c;", "g", "()Ld23/c;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: d23.d$a */
    public static final class a extends Lambda implements Function0<InterfaceC21201c> {

        /* renamed from: d */
        public static final a f73077d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC21201c invoke() {
            throw new IllegalStateException("no shared-ui provider available");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<InterfaceC21201c> m62295a() {
        return f73076a;
    }
}
