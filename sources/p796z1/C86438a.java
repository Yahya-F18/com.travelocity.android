package p796z1;

import android.text.SegmentFinder;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p761y1.C84534a;

/* compiled from: SegmentFinder.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\u00020\u0005*\u00020\u0004H\u0001¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lz1/a;", "", "<init>", "()V", "Lz1/d;", "Landroid/text/SegmentFinder;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz1/d;)Landroid/text/SegmentFinder;", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: z1.a */
/* loaded from: classes.dex */
public final class C86438a {

    /* renamed from: a */
    @NotNull
    public static final C86438a f356724a = new C86438a();

    /* compiled from: SegmentFinder.android.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0004\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0006\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\u0005¨\u0006\t"}, m122960d2 = {"z1/a$a", "Landroid/text/SegmentFinder;", "", "offset", "previousStartBoundary", "(I)I", "previousEndBoundary", "nextStartBoundary", "nextEndBoundary", "ui-text_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: z1.a$a */
    public static final class a extends SegmentFinder {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC86441d f356725a;

        public a(InterfaceC86441d interfaceC86441d) {
            this.f356725a = interfaceC86441d;
        }

        public int nextEndBoundary(int offset) {
            return this.f356725a.mo271229d(offset);
        }

        public int nextStartBoundary(int offset) {
            return this.f356725a.mo271227b(offset);
        }

        public int previousEndBoundary(int offset) {
            return this.f356725a.mo271226a(offset);
        }

        public int previousStartBoundary(int offset) {
            return this.f356725a.mo271228c(offset);
        }
    }

    @NotNull
    /* renamed from: a */
    public final SegmentFinder m271225a(@NotNull InterfaceC86441d interfaceC86441d) {
        return C84534a.m266058a(new a(interfaceC86441d));
    }
}
