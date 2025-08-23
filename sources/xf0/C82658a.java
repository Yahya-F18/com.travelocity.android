package xf0;

import bf0.InterfaceC6448a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import wf0.C79366c;
import wf0.InterfaceC79367d;
import yg0.EnumC85379a;

/* compiled from: ConsentAwareFileMigrator.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ1\u0010\u000f\u001a\u00020\u000e2\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000f\u0010\u0010J1\u0010\u0012\u001a\u00020\u00112\b\u0010\t\u001a\u0004\u0018\u00010\u00022\u0006\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\nH\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lxf0/a;", "Lxf0/e;", "Lyg0/a;", "Lwf0/c;", "fileMover", "Lbf0/a;", "internalLogger", "<init>", "(Lwf0/c;Lbf0/a;)V", "previousState", "Lwf0/d;", "previousFileOrchestrator", "newState", "newFileOrchestrator", "", "b", "(Lyg0/a;Lwf0/d;Lyg0/a;Lwf0/d;)V", "Lxf0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lyg0/a;Lyg0/a;Lwf0/d;Lwf0/d;)Lxf0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwf0/c;", "Lbf0/a;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xf0.a */
/* loaded from: classes17.dex */
public final class C82658a implements InterfaceC82662e<EnumC85379a> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C79366c fileMover;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* compiled from: ConsentAwareFileMigrator.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xf0.a$a */
    public static final class a extends Lambda implements Function0<String> {

        /* renamed from: d */
        public final /* synthetic */ EnumC85379a f341274d;

        /* renamed from: e */
        public final /* synthetic */ EnumC85379a f341275e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(EnumC85379a enumC85379a, EnumC85379a enumC85379a2) {
            super(0);
            this.f341274d = enumC85379a;
            this.f341275e = enumC85379a2;
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final String invoke() {
            return "Unexpected consent migration from " + this.f341274d + " to " + this.f341275e;
        }
    }

    public C82658a(@NotNull C79366c fileMover, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(fileMover, "fileMover");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.fileMover = fileMover;
        this.internalLogger = internalLogger;
    }

    @Override // xf0.InterfaceC82662e
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void mo261123a(EnumC85379a previousState, @NotNull InterfaceC79367d previousFileOrchestrator, @NotNull EnumC85379a newState, @NotNull InterfaceC79367d newFileOrchestrator) {
        Intrinsics.checkNotNullParameter(previousFileOrchestrator, "previousFileOrchestrator");
        Intrinsics.checkNotNullParameter(newState, "newState");
        Intrinsics.checkNotNullParameter(newFileOrchestrator, "newFileOrchestrator");
        m261125c(previousState, newState, previousFileOrchestrator, newFileOrchestrator).run();
    }

    /* renamed from: c */
    public final InterfaceRunnableC82661d m261125c(EnumC85379a previousState, EnumC85379a newState, InterfaceC79367d previousFileOrchestrator, InterfaceC79367d newFileOrchestrator) {
        boolean zM123810e;
        Pair pairM122991a = TuplesKt.m122991a(previousState, newState);
        EnumC85379a enumC85379a = EnumC85379a.PENDING;
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(null, enumC85379a)) ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(null, EnumC85379a.GRANTED)) ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(null, EnumC85379a.NOT_GRANTED)) ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a, EnumC85379a.NOT_GRANTED))) {
            return new C82668k(previousFileOrchestrator.mo250210f(), this.fileMover, this.internalLogger);
        }
        EnumC85379a enumC85379a2 = EnumC85379a.GRANTED;
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a2, enumC85379a)) ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(EnumC85379a.NOT_GRANTED, enumC85379a))) {
            return new C82668k(newFileOrchestrator.mo250210f(), this.fileMover, this.internalLogger);
        }
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a, enumC85379a2))) {
            return new C82664g(previousFileOrchestrator.mo250210f(), newFileOrchestrator.mo250210f(), this.fileMover, this.internalLogger);
        }
        if (Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a, enumC85379a)) ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a2, enumC85379a2)) ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a2, EnumC85379a.NOT_GRANTED))) {
            zM123810e = true;
        } else {
            EnumC85379a enumC85379a3 = EnumC85379a.NOT_GRANTED;
            zM123810e = Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(enumC85379a3, enumC85379a3));
        }
        if (zM123810e ? true : Intrinsics.m123810e(pairM122991a, TuplesKt.m122991a(EnumC85379a.NOT_GRANTED, enumC85379a2))) {
            return new C82665h();
        }
        InterfaceC6448a.b.m28026b(this.internalLogger, InterfaceC6448a.c.WARN, C41063f.m123530q(InterfaceC6448a.d.MAINTAINER, InterfaceC6448a.d.TELEMETRY), new a(previousState, newState), null, false, null, 56, null);
        return new C82665h();
    }
}
