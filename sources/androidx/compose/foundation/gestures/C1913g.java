package androidx.compose.foundation.gestures;

import androidx.compose.foundation.gestures.C1919j;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.IntRange;
import org.jetbrains.annotations.NotNull;
import p165d1.C21063i;
import p500p0.C59138b;
import xv3.InterfaceC84098n;

/* compiled from: BringIntoViewRequestPriorityQueue.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u0003J\u0017\u0010\r\u001a\u00020\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eR\u001a\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/foundation/gestures/g;", "", "<init>", "()V", "Landroidx/compose/foundation/gestures/j$a;", ReqResponseLog.KEY_REQUEST, "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/foundation/gestures/j$a;)Z", "", "d", "", "cause", "b", "(Ljava/lang/Throwable;)V", "Lp0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lp0/b;", "requests", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.gestures.g */
/* loaded from: classes.dex */
public final class C1913g {

    /* renamed from: b */
    public static final int f9298b = C59138b.f235149g;

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C59138b<C1919j.a> requests = new C59138b<>(new C1919j.a[16], 0);

    /* compiled from: BringIntoViewRequestPriorityQueue.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003H\n¢\u0006\u0002\b\u0004"}, m122960d2 = {"<anonymous>", "", "it", "", "invoke"}, m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.foundation.gestures.g$a */
    public static final class a extends Lambda implements Function1<Throwable, Unit> {

        /* renamed from: e */
        public final /* synthetic */ C1919j.a f9301e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C1919j.a aVar) {
            super(1);
            this.f9301e = aVar;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4) {
            invoke2(th4);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Throwable th4) {
            C1913g.this.requests.m185085w(this.f9301e);
        }
    }

    /* renamed from: b */
    public final void m6871b(Throwable cause) {
        C59138b<C1919j.a> c59138b = this.requests;
        int size = c59138b.getSize();
        InterfaceC84098n[] interfaceC84098nArr = new InterfaceC84098n[size];
        for (int i14 = 0; i14 < size; i14++) {
            interfaceC84098nArr[i14] = c59138b.m185078p()[i14].m6919a();
        }
        for (int i15 = 0; i15 < size; i15++) {
            interfaceC84098nArr[i15].mo106804G(cause);
        }
        if (!this.requests.m185081s()) {
            throw new IllegalStateException("uncancelled requests present");
        }
    }

    /* renamed from: c */
    public final boolean m6872c(@NotNull C1919j.a request) {
        C21063i c21063iInvoke = request.m6920b().invoke();
        if (c21063iInvoke == null) {
            InterfaceC84098n<Unit> interfaceC84098nM6919a = request.m6919a();
            Result.Companion companion = Result.INSTANCE;
            interfaceC84098nM6919a.resumeWith(Result.m122974b(Unit.f159932a));
            return false;
        }
        request.m6919a().mo106807O(new a(request));
        IntRange intRange = new IntRange(0, this.requests.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                C21063i c21063iInvoke2 = this.requests.m185078p()[last].m6920b().invoke();
                if (c21063iInvoke2 != null) {
                    C21063i c21063iM61939x = c21063iInvoke.m61939x(c21063iInvoke2);
                    if (Intrinsics.m123810e(c21063iM61939x, c21063iInvoke)) {
                        this.requests.m185066b(last + 1, request);
                        return true;
                    }
                    if (!Intrinsics.m123810e(c21063iM61939x, c21063iInvoke2)) {
                        CancellationException cancellationException = new CancellationException("bringIntoView call interrupted by a newer, non-overlapping call");
                        int size = this.requests.getSize() - 1;
                        if (size <= last) {
                            while (true) {
                                this.requests.m185078p()[last].m6919a().mo106804G(cancellationException);
                                if (size == last) {
                                    break;
                                }
                                size++;
                            }
                        }
                    }
                }
                if (last == first) {
                    break;
                }
                last--;
            }
        }
        this.requests.m185066b(0, request);
        return true;
    }

    /* renamed from: d */
    public final void m6873d() {
        IntRange intRange = new IntRange(0, this.requests.getSize() - 1);
        int first = intRange.getFirst();
        int last = intRange.getLast();
        if (first <= last) {
            while (true) {
                this.requests.m185078p()[first].m6919a().resumeWith(Result.m122974b(Unit.f159932a));
                if (first == last) {
                    break;
                } else {
                    first++;
                }
            }
        }
        this.requests.m185073k();
    }
}
