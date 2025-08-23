package p401l7;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArrayDeque;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p401l7.AbstractC43159d0;
import p401l7.AbstractC43192u;

/* compiled from: CachedPageEventFlow.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0001\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00050\n¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0014\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001d\u0010\u0017\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0016H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u001aR\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR \u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001fR\u0014\u0010#\u001a\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010%R\u0016\u0010)\u001a\u00020'8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010(¨\u0006*"}, m122960d2 = {"Ll7/l;", "", "T", "<init>", "()V", "Ll7/d0;", "event", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ll7/d0;)V", "", "b", "()Ljava/util/List;", "Ll7/d0$a;", "e", "(Ll7/d0$a;)V", "Ll7/d0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ll7/d0$b;)V", "Ll7/d0$c;", "d", "(Ll7/d0$c;)V", "Ll7/d0$d;", PhoneLaunchActivity.TAG, "(Ll7/d0$d;)V", "", "I", "placeholdersBefore", "placeholdersAfter", "Lkotlin/collections/ArrayDeque;", "Ll7/x0;", "Lkotlin/collections/ArrayDeque;", "pages", "Ll7/b0;", "Ll7/b0;", "sourceStates", "Ll7/v;", "Ll7/v;", "mediatorStates", "", "Z", "receivedFirstEvent", "paging-common"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l7.l */
/* loaded from: classes12.dex */
public final class C43174l<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public int placeholdersBefore;

    /* renamed from: b, reason: from kotlin metadata */
    public int placeholdersAfter;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ArrayDeque<TransformablePage<T>> pages = new ArrayDeque<>();

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final C43155b0 sourceStates = new C43155b0();

    /* renamed from: e, reason: from kotlin metadata */
    public LoadStates mediatorStates;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean receivedFirstEvent;

    /* compiled from: CachedPageEventFlow.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: l7.l$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f172486a;

        static {
            int[] iArr = new int[EnumC43196w.values().length];
            try {
                iArr[EnumC43196w.PREPEND.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC43196w.APPEND.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC43196w.REFRESH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f172486a = iArr;
        }
    }

    /* renamed from: a */
    public final void m136238a(@NotNull AbstractC43159d0<T> event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.receivedFirstEvent = true;
        if (event instanceof AbstractC43159d0.b) {
            m136240c((AbstractC43159d0.b) event);
            return;
        }
        if (event instanceof AbstractC43159d0.a) {
            m136242e((AbstractC43159d0.a) event);
        } else if (event instanceof AbstractC43159d0.c) {
            m136241d((AbstractC43159d0.c) event);
        } else if (event instanceof AbstractC43159d0.d) {
            m136243f((AbstractC43159d0.d) event);
        }
    }

    @NotNull
    /* renamed from: b */
    public final List<AbstractC43159d0<T>> m136239b() {
        if (!this.receivedFirstEvent) {
            return C41063f.m123527n();
        }
        ArrayList arrayList = new ArrayList();
        LoadStates loadStatesM136080d = this.sourceStates.m136080d();
        if (this.pages.isEmpty()) {
            arrayList.add(new AbstractC43159d0.c(loadStatesM136080d, this.mediatorStates));
            return arrayList;
        }
        arrayList.add(AbstractC43159d0.b.INSTANCE.m136103c(CollectionsKt.m123352q1(this.pages), this.placeholdersBefore, this.placeholdersAfter, loadStatesM136080d, this.mediatorStates));
        return arrayList;
    }

    /* renamed from: c */
    public final void m136240c(AbstractC43159d0.b<T> event) {
        this.sourceStates.m136078b(event.getSourceLoadStates());
        this.mediatorStates = event.getMediatorLoadStates();
        int i14 = a.f172486a[event.getLoadType().ordinal()];
        if (i14 == 1) {
            this.placeholdersBefore = event.getPlaceholdersBefore();
            Iterator<Integer> it = C41123b.m123986x(event.m136096f().size() - 1, 0).iterator();
            while (it.hasNext()) {
                this.pages.addFirst(event.m136096f().get(((IntIterator) it).nextInt()));
            }
            return;
        }
        if (i14 == 2) {
            this.placeholdersAfter = event.getPlaceholdersAfter();
            this.pages.addAll(event.m136096f());
        } else {
            if (i14 != 3) {
                return;
            }
            this.pages.clear();
            this.placeholdersAfter = event.getPlaceholdersAfter();
            this.placeholdersBefore = event.getPlaceholdersBefore();
            this.pages.addAll(event.m136096f());
        }
    }

    /* renamed from: d */
    public final void m136241d(AbstractC43159d0.c<T> event) {
        this.sourceStates.m136078b(event.getSource());
        this.mediatorStates = event.getMediator();
    }

    /* renamed from: e */
    public final void m136242e(AbstractC43159d0.a<T> event) {
        this.sourceStates.m136079c(event.getLoadType(), AbstractC43192u.NotLoading.INSTANCE.m136337b());
        int i14 = a.f172486a[event.getLoadType().ordinal()];
        int i15 = 0;
        if (i14 == 1) {
            this.placeholdersBefore = event.getPlaceholdersRemaining();
            int iM136089d = event.m136089d();
            while (i15 < iM136089d) {
                this.pages.removeFirst();
                i15++;
            }
            return;
        }
        if (i14 != 2) {
            throw new IllegalArgumentException("Page drop type must be prepend or append");
        }
        this.placeholdersAfter = event.getPlaceholdersRemaining();
        int iM136089d2 = event.m136089d();
        while (i15 < iM136089d2) {
            this.pages.removeLast();
            i15++;
        }
    }

    /* renamed from: f */
    public final void m136243f(AbstractC43159d0.d<T> event) {
        if (event.getSourceLoadStates() != null) {
            this.sourceStates.m136078b(event.getSourceLoadStates());
        }
        if (event.getMediatorLoadStates() != null) {
            this.mediatorStates = event.getMediatorLoadStates();
        }
        this.pages.clear();
        this.placeholdersAfter = 0;
        this.placeholdersBefore = 0;
        this.pages.add(new TransformablePage<>(0, event.m136107a()));
    }
}
