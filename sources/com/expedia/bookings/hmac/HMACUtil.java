package com.expedia.bookings.hmac;

import com.expedia.bookings.platformfeatures.systemevent.SystemEvent;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogLevel;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.BranchConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.nio.charset.Charset;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import mr3.InterfaceC53109a;
import okio.ByteString;
import org.jetbrains.annotations.NotNull;

/* compiled from: HMACUtil.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0004\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/bookings/hmac/HMACUtil;", "", "<init>", "()V", "Companion", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class HMACUtil {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private static final int MAX_RETRY_COUNT = 3;

    /* compiled from: HMACUtil.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ+\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/hmac/HMACUtil$Companion;", "", "<init>", "()V", "", Element.JSON_PROPERTY_KEY, "data", "buildHmacMessage", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "Lmr3/a;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogger;", "eventLogger", "tryCreateHmac", "(Ljava/lang/String;Ljava/lang/String;Lmr3/a;)Ljava/lang/String;", "", "MAX_RETRY_COUNT", "I", "HmacMessageFailure", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {

        /* compiled from: HMACUtil.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u0014\u0010\u0004\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/hmac/HMACUtil$Companion$HmacMessageFailure;", "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEvent;", "<init>", "()V", BranchConstants.BRANCH_EVENT_LEVEL, "Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "getLevel", "()Lcom/expedia/bookings/platformfeatures/systemevent/SystemEventLogLevel;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class HmacMessageFailure implements SystemEvent {
            @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
            @NotNull
            public SystemEventLogLevel getLevel() {
                return SystemEventLogLevel.ERROR;
            }

            @Override // com.expedia.bookings.platformfeatures.systemevent.SystemEvent
            @NotNull
            public String getName() {
                return SystemEvent.DefaultImpls.getName(this);
            }
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private final String buildHmacMessage(String key, String data) throws IllegalStateException, NoSuchAlgorithmException, InvalidKeyException {
            Mac mac = Mac.getInstance("HmacSHA256");
            Charset charset = Charsets.UTF_8;
            byte[] bytes = key.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            mac.init(new SecretKeySpec(bytes, mac.getAlgorithm()));
            byte[] bytes2 = data.getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
            byte[] bArrDoFinal = mac.doFinal(bytes2);
            ByteString.Companion companion = ByteString.INSTANCE;
            Intrinsics.m123812g(bArrDoFinal);
            return companion.m181084of(bArrDoFinal, 0, bArrDoFinal.length).base64();
        }

        @NotNull
        public final String tryCreateHmac(@NotNull String key, @NotNull String data, @NotNull InterfaceC53109a<SystemEventLogger> eventLogger) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(data, "data");
            Intrinsics.checkNotNullParameter(eventLogger, "eventLogger");
            int i14 = 0;
            while (true) {
                try {
                    return this.buildHmacMessage(key, data);
                } catch (NullPointerException e14) {
                    int i15 = i14 + 1;
                    if (i15 == 3) {
                        SystemEventLogger.DefaultImpls.log$default(eventLogger.get(), new HmacMessageFailure(), null, e14, 2, null);
                    }
                    if (i15 >= 3) {
                        return "";
                    }
                    i14 = i15;
                }
            }
        }

        private Companion() {
        }
    }
}
