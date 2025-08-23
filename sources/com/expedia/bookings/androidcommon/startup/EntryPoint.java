package com.expedia.bookings.androidcommon.startup;

import android.content.Intent;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EntryPoint.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0003\n\u000b\fR\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\r\u000e\u000f¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "", "name", "", "getName", "()Ljava/lang/String;", CancelUrlParams.intent, "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "Activity", Constants.SERVICE_HEADER_NAME, "BroadcastReceiver", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint$Activity;", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint$BroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint$Service;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface EntryPoint {

    /* compiled from: EntryPoint.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/EntryPoint$Activity;", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "name", "", CancelUrlParams.intent, "Landroid/content/Intent;", "<init>", "(Ljava/lang/String;Landroid/content/Intent;)V", "getName", "()Ljava/lang/String;", "getIntent", "()Landroid/content/Intent;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Activity implements EntryPoint {
        public static final int $stable = 8;
        private final Intent intent;

        @NotNull
        private final String name;

        public Activity(@NotNull String name, Intent intent) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.intent = intent;
        }

        public static /* synthetic */ Activity copy$default(Activity activity, String str, Intent intent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = activity.name;
            }
            if ((i14 & 2) != 0) {
                intent = activity.intent;
            }
            return activity.copy(str, intent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        @NotNull
        public final Activity copy(@NotNull String name, Intent intent) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Activity(name, intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Activity)) {
                return false;
            }
            Activity activity = (Activity) other;
            return Intrinsics.m123810e(this.name, activity.name) && Intrinsics.m123810e(this.intent, activity.intent);
        }

        @Override // com.expedia.bookings.androidcommon.startup.EntryPoint
        public Intent getIntent() {
            return this.intent;
        }

        @Override // com.expedia.bookings.androidcommon.startup.EntryPoint
        @NotNull
        public String getName() {
            return this.name;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Intent intent = this.intent;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        @NotNull
        public String toString() {
            return "Activity(name=" + this.name + ", intent=" + this.intent + ")";
        }
    }

    /* compiled from: EntryPoint.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u001f\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/EntryPoint$BroadcastReceiver;", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "name", "", CancelUrlParams.intent, "Landroid/content/Intent;", "<init>", "(Ljava/lang/String;Landroid/content/Intent;)V", "getName", "()Ljava/lang/String;", "getIntent", "()Landroid/content/Intent;", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class BroadcastReceiver implements EntryPoint {
        public static final int $stable = 8;
        private final Intent intent;

        @NotNull
        private final String name;

        public BroadcastReceiver(@NotNull String name, Intent intent) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.intent = intent;
        }

        public static /* synthetic */ BroadcastReceiver copy$default(BroadcastReceiver broadcastReceiver, String str, Intent intent, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = broadcastReceiver.name;
            }
            if ((i14 & 2) != 0) {
                intent = broadcastReceiver.intent;
            }
            return broadcastReceiver.copy(str, intent);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: component2, reason: from getter */
        public final Intent getIntent() {
            return this.intent;
        }

        @NotNull
        public final BroadcastReceiver copy(@NotNull String name, Intent intent) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new BroadcastReceiver(name, intent);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BroadcastReceiver)) {
                return false;
            }
            BroadcastReceiver broadcastReceiver = (BroadcastReceiver) other;
            return Intrinsics.m123810e(this.name, broadcastReceiver.name) && Intrinsics.m123810e(this.intent, broadcastReceiver.intent);
        }

        @Override // com.expedia.bookings.androidcommon.startup.EntryPoint
        public Intent getIntent() {
            return this.intent;
        }

        @Override // com.expedia.bookings.androidcommon.startup.EntryPoint
        @NotNull
        public String getName() {
            return this.name;
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            Intent intent = this.intent;
            return iHashCode + (intent == null ? 0 : intent.hashCode());
        }

        @NotNull
        public String toString() {
            return "BroadcastReceiver(name=" + this.name + ", intent=" + this.intent + ")";
        }
    }

    /* compiled from: EntryPoint.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0016\u0010\b\u001a\u0004\u0018\u00010\tX\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/startup/EntryPoint$Service;", "Lcom/expedia/bookings/androidcommon/startup/EntryPoint;", "name", "", "<init>", "(Ljava/lang/String;)V", "getName", "()Ljava/lang/String;", CancelUrlParams.intent, "Landroid/content/Intent;", "getIntent", "()Landroid/content/Intent;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Service implements EntryPoint {
        public static final int $stable = 8;
        private final Intent intent;

        @NotNull
        private final String name;

        public Service(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
        }

        public static /* synthetic */ Service copy$default(Service service, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = service.name;
            }
            return service.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getName() {
            return this.name;
        }

        @NotNull
        public final Service copy(@NotNull String name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return new Service(name);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Service) && Intrinsics.m123810e(this.name, ((Service) other).name);
        }

        @Override // com.expedia.bookings.androidcommon.startup.EntryPoint
        public Intent getIntent() {
            return this.intent;
        }

        @Override // com.expedia.bookings.androidcommon.startup.EntryPoint
        @NotNull
        public String getName() {
            return this.name;
        }

        public int hashCode() {
            return this.name.hashCode();
        }

        @NotNull
        public String toString() {
            return "Service(name=" + this.name + ")";
        }
    }

    Intent getIntent();

    @NotNull
    String getName();
}
