package com.expedia.bookings.sdui;

import android.os.Bundle;
import com.expedia.bookings.androidcommon.navigation.TripsViewArgs;
import com.expedia.bookings.sdui.triplist.AbstractTripsFragment;
import java.util.List;
import kotlin.C33736j;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.serialization.SerializationException;
import org.jetbrains.annotations.NotNull;
import rw3.C66213f;
import sw3.AbstractC70099b;

/* compiled from: TripsHomeFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u000b\u001a\u00020\n8\u0014X\u0094\u0004¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001b\u0010\u0012\u001a\u00020\u000f8TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00148TX\u0094\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0011\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/sdui/TripsHomeFragment;", "Lcom/expedia/bookings/sdui/triplist/AbstractTripsFragment;", "<init>", "()V", "Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "args$delegate", "Li7/j;", "getArgs", "()Lcom/expedia/bookings/sdui/TripsHomeFragmentArgs;", "args", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "tripsViewArgs", "Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "getTripsViewArgs", "()Lcom/expedia/bookings/androidcommon/navigation/TripsViewArgs;", "", "isInAModalActivity$delegate", "Lkotlin/Lazy;", "isInAModalActivity", "()Z", "", "deepLinkStack$delegate", "getDeepLinkStack", "()Ljava/util/List;", "deepLinkStack", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TripsHomeFragment extends AbstractTripsFragment {
    public static final int $stable = 8;

    /* renamed from: args$delegate, reason: from kotlin metadata */
    @NotNull
    private final C33736j args = new C33736j(Reflection.m123839c(TripsHomeFragmentArgs.class), new Function0<Bundle>() { // from class: com.expedia.bookings.sdui.TripsHomeFragment$special$$inlined$navArgs$1
        {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Bundle invoke() {
            Bundle arguments = this.getArguments();
            if (arguments != null) {
                return arguments;
            }
            throw new IllegalStateException("Fragment " + this + " has null arguments");
        }
    });

    @NotNull
    private final TripsViewArgs tripsViewArgs = new TripsViewArgs.Trips((List) null, false, 3, (DefaultConstructorMarker) null);

    /* renamed from: isInAModalActivity$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy isInAModalActivity = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.e
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Boolean.valueOf(TripsHomeFragment.isInAModalActivity_delegate$lambda$0(this.f49030d));
        }
    });

    /* renamed from: deepLinkStack$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deepLinkStack = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.bookings.sdui.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return TripsHomeFragment.deepLinkStack_delegate$lambda$2(this.f49031d);
        }
    });

    /* JADX INFO: Access modifiers changed from: private */
    public static final List deepLinkStack_delegate$lambda$2(TripsHomeFragment tripsHomeFragment) {
        List listM123527n;
        String deepLinkStackJson = tripsHomeFragment.getArgs().getDeepLinkStackJson();
        if (deepLinkStackJson != null) {
            try {
                AbstractC70099b.Companion companion = AbstractC70099b.INSTANCE;
                companion.getSerializersModule();
                listM123527n = (List) companion.mo175548b(new C66213f(TripsViewArgs.INSTANCE.serializer()), deepLinkStackJson);
            } catch (SerializationException e14) {
                tripsHomeFragment.logNonFatalError(e14);
                listM123527n = C41063f.m123527n();
            }
            if (listM123527n != null) {
                return listM123527n;
            }
        }
        return C41063f.m123527n();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final TripsHomeFragmentArgs getArgs() {
        return (TripsHomeFragmentArgs) this.args.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean isInAModalActivity_delegate$lambda$0(TripsHomeFragment tripsHomeFragment) {
        return tripsHomeFragment.getArgs().isInModalActivity();
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment
    @NotNull
    public List<TripsViewArgs> getDeepLinkStack() {
        return (List) this.deepLinkStack.getValue();
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment
    @NotNull
    public TripsViewArgs getTripsViewArgs() {
        return this.tripsViewArgs;
    }

    @Override // com.expedia.bookings.sdui.triplist.AbstractTripsFragment
    public boolean isInAModalActivity() {
        return ((Boolean) this.isInAModalActivity.getValue()).booleanValue();
    }
}
