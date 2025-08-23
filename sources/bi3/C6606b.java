package bi3;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import ci3.C8251a;
import ci3.C8256f;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.facebook.C18749v;
import gi3.C30160g;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import ti3.C72602a;
import yh3.C85472o;

/* compiled from: CodelessLoggingEventListener.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001:\u0002\u0017\nB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\n\u0010\u000bJ+\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\n\u0010\b\u001a\u0006\u0012\u0002\b\u00030\fH\u0007¢\u0006\u0004\b\u000e\u0010\u000fJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0000¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lbi3/b;", "", "<init>", "()V", "Lci3/a;", "mapping", "Landroid/view/View;", "rootView", "hostView", "Lbi3/b$a;", "b", "(Lci3/a;Landroid/view/View;Landroid/view/View;)Lbi3/b$a;", "Landroid/widget/AdapterView;", "Lbi3/b$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lci3/a;Landroid/view/View;Landroid/widget/AdapterView;)Lbi3/b$b;", "", "d", "(Lci3/a;Landroid/view/View;Landroid/view/View;)V", "Landroid/os/Bundle;", "parameters", PhoneLaunchActivity.TAG, "(Landroid/os/Bundle;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: bi3.b */
/* loaded from: classes7.dex */
public final class C6606b {

    /* renamed from: a */
    @NotNull
    public static final C6606b f34713a = new C6606b();

    /* compiled from: CodelessLoggingEventListener.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001c\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0011R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\"\u0010\u001d\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lbi3/b$a;", "Landroid/view/View$OnClickListener;", "Lci3/a;", "mapping", "Landroid/view/View;", "rootView", "hostView", "<init>", "(Lci3/a;Landroid/view/View;Landroid/view/View;)V", "view", "", "onClick", "(Landroid/view/View;)V", "d", "Lci3/a;", "Ljava/lang/ref/WeakReference;", "e", "Ljava/lang/ref/WeakReference;", PhoneLaunchActivity.TAG, "g", "Landroid/view/View$OnClickListener;", "existingOnClickListener", "", "h", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "setSupportCodelessLogging", "(Z)V", "supportCodelessLogging", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.b$a */
    public static final class a implements View.OnClickListener {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public C8251a mapping;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public WeakReference<View> hostView;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public WeakReference<View> rootView;

        /* renamed from: g, reason: from kotlin metadata */
        public View.OnClickListener existingOnClickListener;

        /* renamed from: h, reason: from kotlin metadata */
        public boolean supportCodelessLogging;

        public a(@NotNull C8251a mapping, @NotNull View rootView, @NotNull View hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.mapping = mapping;
            this.hostView = new WeakReference<>(hostView);
            this.rootView = new WeakReference<>(rootView);
            this.existingOnClickListener = C8256f.m33753g(hostView);
            this.supportCodelessLogging = true;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSupportCodelessLogging() {
            return this.supportCodelessLogging;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(@NotNull View view) {
            if (C72602a.m228783d(this)) {
                return;
            }
            try {
                if (C72602a.m228783d(this)) {
                    return;
                }
                try {
                    Intrinsics.checkNotNullParameter(view, "view");
                    View.OnClickListener onClickListener = this.existingOnClickListener;
                    if (onClickListener != null) {
                        onClickListener.onClick(view);
                    }
                    View view2 = this.rootView.get();
                    View view3 = this.hostView.get();
                    if (view2 == null || view3 == null) {
                        return;
                    }
                    C6606b c6606b = C6606b.f34713a;
                    C6606b.m28694d(this.mapping, view2, view3);
                } catch (Throwable th4) {
                    C72602a.m228781b(th4, this);
                }
            } catch (Throwable th5) {
                C72602a.m228781b(th5, this);
            }
        }
    }

    /* compiled from: CodelessLoggingEventListener.kt */
    @Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\u0010\u0007\u001a\u0006\u0012\u0002\b\u00030\u0006¢\u0006\u0004\b\b\u0010\tJ5\u0010\u0011\u001a\u00020\u00102\f\u0010\n\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00062\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R \u0010\u0007\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u001c\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0017R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\"\u0010#\u001a\u00020\u001c8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"¨\u0006$"}, m122960d2 = {"Lbi3/b$b;", "Landroid/widget/AdapterView$OnItemClickListener;", "Lci3/a;", "mapping", "Landroid/view/View;", "rootView", "Landroid/widget/AdapterView;", "hostView", "<init>", "(Lci3/a;Landroid/view/View;Landroid/widget/AdapterView;)V", LocalState.JSON_PROPERTY_PARENT, "view", "", "position", "", "id", "", "onItemClick", "(Landroid/widget/AdapterView;Landroid/view/View;IJ)V", "d", "Lci3/a;", "Ljava/lang/ref/WeakReference;", "e", "Ljava/lang/ref/WeakReference;", PhoneLaunchActivity.TAG, "g", "Landroid/widget/AdapterView$OnItemClickListener;", "existingOnItemClickListener", "", "h", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "setSupportCodelessLogging", "(Z)V", "supportCodelessLogging", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: bi3.b$b */
    public static final class b implements AdapterView.OnItemClickListener {

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public C8251a mapping;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public WeakReference<AdapterView<?>> hostView;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public WeakReference<View> rootView;

        /* renamed from: g, reason: from kotlin metadata */
        public AdapterView.OnItemClickListener existingOnItemClickListener;

        /* renamed from: h, reason: from kotlin metadata */
        public boolean supportCodelessLogging;

        public b(@NotNull C8251a mapping, @NotNull View rootView, @NotNull AdapterView<?> hostView) {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            this.mapping = mapping;
            this.hostView = new WeakReference<>(hostView);
            this.rootView = new WeakReference<>(rootView);
            this.existingOnItemClickListener = hostView.getOnItemClickListener();
            this.supportCodelessLogging = true;
        }

        /* renamed from: a, reason: from getter */
        public final boolean getSupportCodelessLogging() {
            return this.supportCodelessLogging;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> parent, @NotNull View view, int position, long id4) {
            Intrinsics.checkNotNullParameter(view, "view");
            AdapterView.OnItemClickListener onItemClickListener = this.existingOnItemClickListener;
            if (onItemClickListener != null) {
                onItemClickListener.onItemClick(parent, view, position, id4);
            }
            View view2 = this.rootView.get();
            AdapterView<?> adapterView = this.hostView.get();
            if (view2 == null || adapterView == null) {
                return;
            }
            C6606b c6606b = C6606b.f34713a;
            C6606b.m28694d(this.mapping, view2, adapterView);
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final a m28692b(@NotNull C8251a mapping, @NotNull View rootView, @NotNull View hostView) {
        if (C72602a.m228783d(C6606b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new a(mapping, rootView, hostView);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6606b.class);
            return null;
        }
    }

    @JvmStatic
    @NotNull
    /* renamed from: c */
    public static final b m28693c(@NotNull C8251a mapping, @NotNull View rootView, @NotNull AdapterView<?> hostView) {
        if (C72602a.m228783d(C6606b.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            return new b(mapping, rootView, hostView);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6606b.class);
            return null;
        }
    }

    @JvmStatic
    /* renamed from: d */
    public static final void m28694d(@NotNull C8251a mapping, @NotNull View rootView, @NotNull View hostView) {
        if (C72602a.m228783d(C6606b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(mapping, "mapping");
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            Intrinsics.checkNotNullParameter(hostView, "hostView");
            final String eventName = mapping.getEventName();
            final Bundle bundleM28725b = C6611g.INSTANCE.m28725b(mapping, rootView, hostView);
            f34713a.m28696f(bundleM28725b);
            C18749v.m49450t().execute(new Runnable() { // from class: bi3.a
                @Override // java.lang.Runnable
                public final void run() {
                    C6606b.m28695e(eventName, bundleM28725b);
                }
            });
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6606b.class);
        }
    }

    /* renamed from: e */
    public static final void m28695e(String eventName, Bundle parameters) {
        if (C72602a.m228783d(C6606b.class)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(eventName, "$eventName");
            Intrinsics.checkNotNullParameter(parameters, "$parameters");
            C85472o.INSTANCE.m268578g(C18749v.m49442l()).m268570d(eventName, parameters);
        } catch (Throwable th4) {
            C72602a.m228781b(th4, C6606b.class);
        }
    }

    /* renamed from: f */
    public final void m28696f(@NotNull Bundle parameters) {
        if (C72602a.m228783d(this)) {
            return;
        }
        try {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            String string = parameters.getString("_valueToSum");
            if (string != null) {
                parameters.putDouble("_valueToSum", C30160g.m90015g(string));
            }
            parameters.putString("_is_fb_codeless", "1");
        } catch (Throwable th4) {
            C72602a.m228781b(th4, this);
        }
    }
}
