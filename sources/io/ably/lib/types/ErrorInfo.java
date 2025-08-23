package io.ably.lib.types;

import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.io.IOException;
import java.net.NoRouteToHostException;
import java.net.UnknownHostException;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class ErrorInfo {
    private static final String HREF_BASE = "https://help.ably.io/error/";
    private static final String TAG = "io.ably.lib.types.ErrorInfo";
    public int code;
    public String href;
    public String message;
    public int statusCode;

    public ErrorInfo() {
    }

    public static ErrorInfo fromMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        return new ErrorInfo().readMsgpack(messageUnpacker);
    }

    public static ErrorInfo fromMsgpackBody(byte[] bArr) throws IOException {
        return fromMsgpackBody(Serialisation.msgpackUnpackerConfig.newUnpacker(bArr));
    }

    public static ErrorInfo fromResponseStatus(String str, int i14) {
        return new ErrorInfo(str, i14, i14 * 100);
    }

    public static ErrorInfo fromThrowable(Throwable th4) {
        if ((th4 instanceof UnknownHostException) || (th4 instanceof NoRouteToHostException)) {
            return new ErrorInfo(th4.getLocalizedMessage(), TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 50002);
        }
        if (th4 instanceof IOException) {
            return new ErrorInfo(th4.getLocalizedMessage(), TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, 50000);
        }
        return new ErrorInfo("Unexpected exception: " + th4.getLocalizedMessage(), 50000, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY);
    }

    private static String href(int i14) {
        return HREF_BASE + i14;
    }

    private String logMessage() {
        String str = this.message;
        if (str == null) {
            str = "";
        }
        String strHref = this.href;
        if (strHref == null) {
            int i14 = this.code;
            strHref = i14 > 0 ? href(i14) : null;
        }
        if (strHref == null || str.contains(strHref)) {
            return str;
        }
        return str + " (See " + strHref + ")";
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErrorInfo)) {
            return false;
        }
        ErrorInfo errorInfo = (ErrorInfo) obj;
        if (this.code == errorInfo.code && this.statusCode == errorInfo.statusCode) {
            String str = this.message;
            String str2 = errorInfo.message;
            if (str == str2) {
                return true;
            }
            if (str != null && str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    public ErrorInfo readMsgpack(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            if (!messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                strIntern.getClass();
                switch (strIntern) {
                    case "code":
                        this.code = messageUnpacker.unpackInt();
                        break;
                    case "href":
                        this.href = messageUnpacker.unpackString();
                        break;
                    case "statusCode":
                        this.statusCode = messageUnpacker.unpackInt();
                        break;
                    case "message":
                        this.message = messageUnpacker.unpackString();
                        break;
                    default:
                        Log.m104750v(TAG, "Unexpected field: " + strIntern);
                        messageUnpacker.skipValue();
                        break;
                }
            } else {
                messageUnpacker.unpackNil();
            }
        }
        return this;
    }

    public String toString() {
        StringBuilder sb4 = new StringBuilder("{ErrorInfo");
        sb4.append(" message=");
        sb4.append(logMessage());
        if (this.code > 0) {
            sb4.append(" code=");
            sb4.append(this.code);
        }
        if (this.statusCode > 0) {
            sb4.append(" statusCode=");
            sb4.append(this.statusCode);
        }
        if (this.href != null) {
            sb4.append(" href=");
            sb4.append(this.href);
        }
        sb4.append('}');
        return sb4.toString();
    }

    public ErrorInfo(String str, int i14) {
        this.code = i14;
        this.message = str;
    }

    private static ErrorInfo fromMsgpackBody(MessageUnpacker messageUnpacker) throws IOException {
        int iUnpackMapHeader = messageUnpacker.unpackMapHeader();
        ErrorInfo errorInfoFromMsgpack = null;
        for (int i14 = 0; i14 < iUnpackMapHeader; i14++) {
            String strIntern = messageUnpacker.unpackString().intern();
            if (messageUnpacker.getNextFormat().equals(MessageFormat.NIL)) {
                messageUnpacker.unpackNil();
            } else {
                strIntern.getClass();
                if (!strIntern.equals("error")) {
                    Log.m104750v(TAG, "Unexpected field: " + strIntern);
                    messageUnpacker.skipValue();
                } else {
                    errorInfoFromMsgpack = fromMsgpack(messageUnpacker);
                }
            }
        }
        return errorInfoFromMsgpack;
    }

    public ErrorInfo(String str, int i14, int i15) {
        this(str, i15);
        this.statusCode = i14;
        if (i15 > 0) {
            this.href = href(i15);
        }
    }
}
