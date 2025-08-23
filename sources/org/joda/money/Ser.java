package org.joda.money;

import java.io.Externalizable;
import java.io.IOException;
import java.io.InvalidClassException;
import java.io.InvalidObjectException;
import java.io.ObjectInput;
import java.io.ObjectOutput;
import java.io.StreamCorruptedException;
import java.math.BigDecimal;
import java.math.BigInteger;

/* loaded from: classes11.dex */
final class Ser implements Externalizable {
    private Object object;
    private byte type;

    public Ser() {
    }

    private Object readResolve() {
        return this.object;
    }

    /* renamed from: a */
    public final BigMoney m182437a(ObjectInput objectInput) throws IOException {
        CurrencyUnit currencyUnitM182438b = m182438b(objectInput);
        byte[] bArr = new byte[objectInput.readInt()];
        objectInput.readFully(bArr);
        return new BigMoney(currencyUnitM182438b, new BigDecimal(new BigInteger(bArr), objectInput.readInt()));
    }

    /* renamed from: b */
    public final CurrencyUnit m182438b(ObjectInput objectInput) throws IOException {
        String utf = objectInput.readUTF();
        CurrencyUnit currencyUnitM182423q = CurrencyUnit.m182423q(utf);
        if (currencyUnitM182423q.m182429m() != objectInput.readShort()) {
            throw new InvalidObjectException("Deserialization found a mismatch in the numeric code for currency " + utf);
        }
        if (currencyUnitM182423q.m182428l() == objectInput.readShort()) {
            return currencyUnitM182423q;
        }
        throw new InvalidObjectException("Deserialization found a mismatch in the decimal places for currency " + utf);
    }

    /* renamed from: c */
    public final void m182439c(ObjectOutput objectOutput, BigMoney bigMoney) throws IOException {
        m182440d(objectOutput, bigMoney.m182418m());
        byte[] byteArray = bigMoney.m182417l().unscaledValue().toByteArray();
        objectOutput.writeInt(byteArray.length);
        objectOutput.write(byteArray);
        objectOutput.writeInt(bigMoney.m182419p());
    }

    /* renamed from: d */
    public final void m182440d(ObjectOutput objectOutput, CurrencyUnit currencyUnit) throws IOException {
        objectOutput.writeUTF(currencyUnit.m182426b());
        objectOutput.writeShort(currencyUnit.m182429m());
        objectOutput.writeShort(currencyUnit.m182428l());
    }

    @Override // java.io.Externalizable
    public void readExternal(ObjectInput objectInput) throws IOException, ClassNotFoundException {
        byte b14 = objectInput.readByte();
        this.type = b14;
        if (b14 == 66) {
            this.object = m182437a(objectInput);
        } else if (b14 == 67) {
            this.object = m182438b(objectInput);
        } else {
            if (b14 != 77) {
                throw new StreamCorruptedException("Serialization input has invalid type");
            }
            this.object = new Money(m182437a(objectInput));
        }
    }

    @Override // java.io.Externalizable
    public void writeExternal(ObjectOutput objectOutput) throws IOException {
        objectOutput.writeByte(this.type);
        byte b14 = this.type;
        if (b14 == 66) {
            m182439c(objectOutput, (BigMoney) this.object);
        } else if (b14 == 67) {
            m182440d(objectOutput, (CurrencyUnit) this.object);
        } else {
            if (b14 != 77) {
                throw new InvalidClassException("Joda-Money bug: Serialization broken");
            }
            m182439c(objectOutput, ((Money) this.object).mo175688a());
        }
    }

    public Ser(byte b14, Object obj) {
        this.type = b14;
        this.object = obj;
    }
}
