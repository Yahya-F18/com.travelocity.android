package com.quantummetric.instrument.internal;

import android.view.View;
import androidx.annotation.NonNull;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.quantummetric.instrument.internal.C19908ad;

/* renamed from: com.quantummetric.instrument.internal.aq */
/* loaded from: classes11.dex */
public final class C19921aq extends C19919ao {

    /* renamed from: b */
    @NonNull
    private final C19908ad.a f66770b;

    public C19921aq(View view, @NonNull C19908ad.a aVar) {
        super(view);
        this.f66770b = aVar;
    }

    /* renamed from: a */
    public final boolean m56313a() {
        return this.f66770b.f66562b > 0;
    }

    /* renamed from: d */
    public final int m56314d() {
        return Math.max(this.f66770b.f66562b, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
    }

    /* renamed from: e */
    public final boolean m56315e() {
        return this.f66770b.f66563c;
    }

    /* renamed from: f */
    public final boolean m56316f() {
        return this.f66770b.f66561a;
    }
}
