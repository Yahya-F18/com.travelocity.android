package com.expedia.cars.components.oneKey;

import android.content.Context;
import com.expedia.cars.common.ViewEvent;
import iz2.InterfaceC35840b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneKeyEvents.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0002\u0004\u0005B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0002\u0006\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "Lcom/expedia/cars/common/ViewEvent;", "<init>", "()V", "UpdateOneKeyStatus", "OneKeyAction", "Lcom/expedia/cars/components/oneKey/OneKeyEvents$OneKeyAction;", "Lcom/expedia/cars/components/oneKey/OneKeyEvents$UpdateOneKeyStatus;", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public abstract class OneKeyEvents implements ViewEvent {
    public static final int $stable = 0;

    /* compiled from: OneKeyEvents.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\b\u0010\tJ\u0012\u0010\n\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ&\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001b\u001a\u0004\b\u001c\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/cars/components/oneKey/OneKeyEvents$OneKeyAction;", "Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "Liz2/b;", "linkAction", "Landroid/content/Context;", "context", "<init>", "(Liz2/b;Landroid/content/Context;)V", "component1", "()Liz2/b;", "component2", "()Landroid/content/Context;", "copy", "(Liz2/b;Landroid/content/Context;)Lcom/expedia/cars/components/oneKey/OneKeyEvents$OneKeyAction;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Liz2/b;", "getLinkAction", "Landroid/content/Context;", "getContext", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class OneKeyAction extends OneKeyEvents {
        public static final int $stable = 8;
        private final Context context;

        @NotNull
        private final InterfaceC35840b linkAction;

        public /* synthetic */ OneKeyAction(InterfaceC35840b interfaceC35840b, Context context, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(interfaceC35840b, (i14 & 2) != 0 ? null : context);
        }

        public static /* synthetic */ OneKeyAction copy$default(OneKeyAction oneKeyAction, InterfaceC35840b interfaceC35840b, Context context, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                interfaceC35840b = oneKeyAction.linkAction;
            }
            if ((i14 & 2) != 0) {
                context = oneKeyAction.context;
            }
            return oneKeyAction.copy(interfaceC35840b, context);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final InterfaceC35840b getLinkAction() {
            return this.linkAction;
        }

        /* renamed from: component2, reason: from getter */
        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final OneKeyAction copy(@NotNull InterfaceC35840b linkAction, Context context) {
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            return new OneKeyAction(linkAction, context);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OneKeyAction)) {
                return false;
            }
            OneKeyAction oneKeyAction = (OneKeyAction) other;
            return Intrinsics.m123810e(this.linkAction, oneKeyAction.linkAction) && Intrinsics.m123810e(this.context, oneKeyAction.context);
        }

        public final Context getContext() {
            return this.context;
        }

        @NotNull
        public final InterfaceC35840b getLinkAction() {
            return this.linkAction;
        }

        public int hashCode() {
            int iHashCode = this.linkAction.hashCode() * 31;
            Context context = this.context;
            return iHashCode + (context == null ? 0 : context.hashCode());
        }

        @NotNull
        public String toString() {
            return "OneKeyAction(linkAction=" + this.linkAction + ", context=" + this.context + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public OneKeyAction(@NotNull InterfaceC35840b linkAction, Context context) {
            super(null);
            Intrinsics.checkNotNullParameter(linkAction, "linkAction");
            this.linkAction = linkAction;
            this.context = context;
        }
    }

    /* compiled from: OneKeyEvents.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u00032\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/cars/components/oneKey/OneKeyEvents$UpdateOneKeyStatus;", "Lcom/expedia/cars/components/oneKey/OneKeyEvents;", "showOneKey", "", "<init>", "(Z)V", "getShowOneKey", "()Z", "component1", "copy", "equals", "other", "", "hashCode", "", "toString", "", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UpdateOneKeyStatus extends OneKeyEvents {
        public static final int $stable = 0;
        private final boolean showOneKey;

        public UpdateOneKeyStatus(boolean z14) {
            super(null);
            this.showOneKey = z14;
        }

        public static /* synthetic */ UpdateOneKeyStatus copy$default(UpdateOneKeyStatus updateOneKeyStatus, boolean z14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                z14 = updateOneKeyStatus.showOneKey;
            }
            return updateOneKeyStatus.copy(z14);
        }

        /* renamed from: component1, reason: from getter */
        public final boolean getShowOneKey() {
            return this.showOneKey;
        }

        @NotNull
        public final UpdateOneKeyStatus copy(boolean showOneKey) {
            return new UpdateOneKeyStatus(showOneKey);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UpdateOneKeyStatus) && this.showOneKey == ((UpdateOneKeyStatus) other).showOneKey;
        }

        public final boolean getShowOneKey() {
            return this.showOneKey;
        }

        public int hashCode() {
            return Boolean.hashCode(this.showOneKey);
        }

        @NotNull
        public String toString() {
            return "UpdateOneKeyStatus(showOneKey=" + this.showOneKey + ")";
        }
    }

    public /* synthetic */ OneKeyEvents(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    private OneKeyEvents() {
    }
}
