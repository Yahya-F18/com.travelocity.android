package d23;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.AbstractC53500u1;
import kotlin.C53482q;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import v03.InterfaceC77015u;

/* compiled from: ULExperiementProvider.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001f\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00008\u0006¢\u0006\f\n\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0002\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"Ln0/u1;", "Lv03/u;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ln0/u1;", "()Ln0/u1;", "LocalExperiment", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: d23.h */
/* loaded from: classes3.dex */
public final class C21206h {

    /* renamed from: a */
    @NotNull
    public static final AbstractC53500u1<InterfaceC77015u> f73098a = C53482q.m167588d(null, a.f73099d, 1, null);

    /* compiled from: ULExperiementProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lv03/u;", "g", "()Lv03/u;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: d23.h$a */
    public static final class a extends Lambda implements Function0<InterfaceC77015u> {

        /* renamed from: d */
        public static final a f73099d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC77015u invoke() {
            throw new IllegalStateException("no experiment provider available");
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC53500u1<InterfaceC77015u> m62314a() {
        return f73098a;
    }
}
