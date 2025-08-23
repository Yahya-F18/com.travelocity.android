package io.ably.lib.types;

import com.google.gson.AbstractC19433k;
import com.google.gson.C19434l;
import com.google.gson.C19435m;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import io.ably.lib.util.AgentHeaderCreator;
import io.ably.lib.util.Base64Coder;
import io.ably.lib.util.Crypto;
import io.ably.lib.util.Log;
import io.ably.lib.util.Serialisation;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.regex.Pattern;
import mj0.C52311a;
import mj0.C52312b;
import org.msgpack.core.MessageFormat;
import org.msgpack.core.MessagePacker;
import org.msgpack.core.MessageUnpacker;

/* loaded from: classes11.dex */
public class BaseMessage implements Cloneable {
    private static final String CLIENT_ID = "clientId";
    private static final String CONNECTION_ID = "connectionId";
    private static final String DATA = "data";
    private static final String ENCODING = "encoding";

    /* renamed from: ID */
    private static final String f133622ID = "id";
    private static final String TIMESTAMP = "timestamp";
    public String clientId;
    public String connectionId;
    public Object data;
    public String encoding;

    /* renamed from: id */
    public String f133623id;
    public long timestamp;
    private static final C52311a vcdiffDecoder = C52312b.m164533d().m164534a();
    private static Pattern xformPattern = Pattern.compile("([\\-\\w]+)(\\+([\\-\\w]+))?");
    private static final String TAG = BaseMessage.class.getName();

    private String join(String[] strArr, char c14, int i14, int i15) {
        StringBuilder sb4 = new StringBuilder(strArr[i14]);
        for (int i16 = i14 + 1; i16 < i15; i16++) {
            sb4.append(c14);
            sb4.append(strArr[i16]);
        }
        return sb4.toString();
    }

    public static C19435m toJsonObject(BaseMessage baseMessage) {
        String str;
        C19435m c19435m = new C19435m();
        Object obj = baseMessage.data;
        String str2 = baseMessage.encoding;
        if (obj != null) {
            if (obj instanceof byte[]) {
                c19435m.m53962A("data", new String(Base64Coder.encode((byte[]) obj)));
                if (str2 == null) {
                    str = "base64";
                } else {
                    str = str2 + "/base64";
                }
                str2 = str;
            } else {
                c19435m.m53962A("data", obj.toString());
            }
            if (str2 != null) {
                c19435m.m53962A(ENCODING, str2);
            }
        }
        String str3 = baseMessage.f133623id;
        if (str3 != null) {
            c19435m.m53962A("id", str3);
        }
        String str4 = baseMessage.clientId;
        if (str4 != null) {
            c19435m.m53962A("clientId", str4);
        }
        String str5 = baseMessage.connectionId;
        if (str5 != null) {
            c19435m.m53962A("connectionId", str5);
        }
        return c19435m;
    }

    private static byte[] vcdiffApply(byte[] bArr, byte[] bArr2) throws MessageDecodeException {
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            vcdiffDecoder.m164532b(bArr2, bArr, byteArrayOutputStream);
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th4) {
            throw MessageDecodeException.fromThrowableAndErrorInfo(th4, new ErrorInfo("VCDIFF delta decode failed", 400, 40018));
        }
    }

    public int countFields() {
        int i14 = this.timestamp > 0 ? 1 : 0;
        if (this.f133623id != null) {
            i14++;
        }
        if (this.clientId != null) {
            i14++;
        }
        if (this.connectionId != null) {
            i14++;
        }
        if (this.encoding != null) {
            i14++;
        }
        return this.data != null ? i14 + 1 : i14;
    }

    public void decode(ChannelOptions channelOptions) throws MessageDecodeException {
        decode(channelOptions, new DecodingContext());
    }

    public void encode(ChannelOptions channelOptions) throws AblyException {
        String str;
        String str2;
        Object obj = this.data;
        String str3 = "";
        if (obj != null) {
            if (obj instanceof AbstractC19433k) {
                this.data = Serialisation.gson.m53916w((AbstractC19433k) obj);
                StringBuilder sb4 = new StringBuilder();
                if (this.encoding == null) {
                    str2 = "";
                } else {
                    str2 = this.encoding + AgentHeaderCreator.AGENT_DIVIDER;
                }
                sb4.append(str2);
                sb4.append(TypeaheadConstants.RESPONSE_FORMAT);
                this.encoding = sb4.toString();
            }
            Object obj2 = this.data;
            if (obj2 instanceof String) {
                if (channelOptions != null && channelOptions.encrypted) {
                    try {
                        this.data = ((String) obj2).getBytes("UTF-8");
                    } catch (UnsupportedEncodingException unused) {
                    }
                    StringBuilder sb5 = new StringBuilder();
                    if (this.encoding == null) {
                        str = "";
                    } else {
                        str = this.encoding + AgentHeaderCreator.AGENT_DIVIDER;
                    }
                    sb5.append(str);
                    sb5.append("utf-8");
                    this.encoding = sb5.toString();
                }
            } else if (!(obj2 instanceof byte[])) {
                Log.m104744d(TAG, "Message data must be either `byte[]`, `String` or `JSONElement`; implicit coercion of other types to String is deprecated");
                throw AblyException.fromErrorInfo(new ErrorInfo("Invalid message data or encoding", 400, 40013));
            }
        }
        if (channelOptions == null || !channelOptions.encrypted) {
            return;
        }
        Crypto.EncryptingChannelCipher encipher = channelOptions.getCipherSet().getEncipher();
        this.data = encipher.encrypt((byte[]) this.data);
        StringBuilder sb6 = new StringBuilder();
        if (this.encoding != null) {
            str3 = this.encoding + AgentHeaderCreator.AGENT_DIVIDER;
        }
        sb6.append(str3);
        sb6.append("cipher+");
        sb6.append(encipher.getAlgorithm());
        this.encoding = sb6.toString();
    }

    public void getDetails(StringBuilder sb4) {
        if (this.clientId != null) {
            sb4.append(" clientId=");
            sb4.append(this.clientId);
        }
        if (this.connectionId != null) {
            sb4.append(" connectionId=");
            sb4.append(this.connectionId);
        }
        if (this.data != null) {
            sb4.append(" data=");
            sb4.append(this.data);
        }
        if (this.encoding != null) {
            sb4.append(" encoding=");
            sb4.append(this.encoding);
        }
        if (this.f133623id != null) {
            sb4.append(" id=");
            sb4.append(this.f133623id);
        }
    }

    public void read(C19435m c19435m) throws MessageDecodeException {
        Long l14 = readLong(c19435m, "timestamp");
        if (l14 != null) {
            this.timestamp = l14.longValue();
        }
        this.f133623id = readString(c19435m, "id");
        this.clientId = readString(c19435m, "clientId");
        this.connectionId = readString(c19435m, "connectionId");
        this.encoding = readString(c19435m, ENCODING);
        this.data = readString(c19435m, "data");
    }

    public boolean readField(MessageUnpacker messageUnpacker, String str, MessageFormat messageFormat) throws IOException {
        str.getClass();
        switch (str) {
            case "id":
                this.f133623id = messageUnpacker.unpackString();
                return true;
            case "data":
                if (!messageFormat.getValueType().m192269b()) {
                    this.data = messageUnpacker.unpackString();
                    return true;
                }
                byte[] bArr = new byte[messageUnpacker.unpackBinaryHeader()];
                messageUnpacker.readPayload(bArr);
                this.data = bArr;
                return true;
            case "timestamp":
                this.timestamp = messageUnpacker.unpackLong();
                return true;
            case "clientId":
                this.clientId = messageUnpacker.unpackString();
                return true;
            case "encoding":
                this.encoding = messageUnpacker.unpackString();
                return true;
            case "connectionId":
                this.connectionId = messageUnpacker.unpackString();
                return true;
            default:
                return false;
        }
    }

    public Long readLong(C19435m c19435m, String str) {
        AbstractC19433k abstractC19433kM53965D = c19435m.m53965D(str);
        if (abstractC19433kM53965D == null || (abstractC19433kM53965D instanceof C19434l)) {
            return null;
        }
        return Long.valueOf(abstractC19433kM53965D.mo53947m());
    }

    public String readString(C19435m c19435m, String str) {
        AbstractC19433k abstractC19433kM53965D = c19435m.m53965D(str);
        if (abstractC19433kM53965D == null || (abstractC19433kM53965D instanceof C19434l)) {
            return null;
        }
        return abstractC19433kM53965D.mo53949o();
    }

    public void writeFields(MessagePacker messagePacker) throws IOException {
        if (this.timestamp > 0) {
            messagePacker.packString("timestamp");
            messagePacker.packLong(this.timestamp);
        }
        if (this.f133623id != null) {
            messagePacker.packString("id");
            messagePacker.packString(this.f133623id);
        }
        if (this.clientId != null) {
            messagePacker.packString("clientId");
            messagePacker.packString(this.clientId);
        }
        if (this.connectionId != null) {
            messagePacker.packString("connectionId");
            messagePacker.packString(this.connectionId);
        }
        if (this.encoding != null) {
            messagePacker.packString(ENCODING);
            messagePacker.packString(this.encoding);
        }
        if (this.data != null) {
            messagePacker.packString("data");
            Object obj = this.data;
            if (!(obj instanceof byte[])) {
                messagePacker.packString(obj.toString());
                return;
            }
            byte[] bArr = (byte[]) obj;
            messagePacker.packBinaryHeader(bArr.length);
            messagePacker.writePayload(bArr);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void decode(io.ably.lib.types.ChannelOptions r14, io.ably.lib.types.DecodingContext r15) throws io.ably.lib.types.MessageDecodeException {
        /*
            Method dump skipped, instructions count: 306
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ably.lib.types.BaseMessage.decode(io.ably.lib.types.ChannelOptions, io.ably.lib.types.DecodingContext):void");
    }
}
