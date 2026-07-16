// Copyright (c) FIRST and other WPILib contributors.
// Open Source Software; you can modify and/or share it under the terms of
// the WPILib BSD license file in the root directory of this project.

package frc.robot;

import com.ctre.phoenix.motorcontrol.NeutralMode;
import com.ctre.phoenix.motorcontrol.can.WPI_VictorSPX;
import com.revrobotics.PersistMode;
import com.revrobotics.ResetMode;
import com.revrobotics.spark.SparkLowLevel.MotorType;
import com.revrobotics.spark.SparkMax;
import com.revrobotics.spark.config.SparkBaseConfig.IdleMode;
import com.revrobotics.spark.config.SparkMaxConfig;

import edu.wpi.first.wpilibj.TimedRobot;
import edu.wpi.first.wpilibj.smartdashboard.SmartDashboard;
import edu.wpi.first.wpilibj2.command.button.CommandXboxController;

/**
 * The methods in this class are called automatically corresponding to each
 * mode, as described in
 * the TimedRobot documentation. If you change the name of this class or the
 * package after creating
 * this project, you must also update the Main.java file in the project.
 */
public class Robot extends TimedRobot {

  WPI_VictorSPX m_frontleftMotor = new WPI_VictorSPX(1);
  WPI_VictorSPX m_frontrightMotor = new WPI_VictorSPX(3);
  WPI_VictorSPX m_backleftMotor = new WPI_VictorSPX(2);
  WPI_VictorSPX m_backrightMotor = new WPI_VictorSPX(4);

  SparkMax armMotor = new SparkMax(6, MotorType.kBrushless);
  SparkMaxConfig armConfig = new SparkMaxConfig();

  CommandXboxController m_driverController = new CommandXboxController(0);
  static final int ARM_CURRENT_LIMIT = 20;
  static final double ARM_OUTPUT_POWER = 0.4;
  @Override
  public void robotInit() {

    m_frontleftMotor.setInverted(false);
    m_frontrightMotor.setInverted(true);
    m_backleftMotor.setInverted(false);
    m_backrightMotor.setInverted(true);
    armConfig.inverted(true);
    armConfig.idleMode(IdleMode.kBrake);
    armConfig.smartCurrentLimit(ARM_CURRENT_LIMIT);
    armMotor.configure(armConfig, ResetMode.kResetSafeParameters, PersistMode.kPersistParameters);
  }

  /**
   * This function is called every 20 ms, no matter the mode. Use this for items
   * like diagnostics
   * that you want ran during disabled, autonomous, teleoperated and test.
   *
   * <p>
   * This runs after the mode specific periodic functions, but before LiveWindow
   * and
   * SmartDashboard integrated updating.
   */
  @Override
  public void robotPeriodic() {
  }

  /** This function is called once when teleop is enabled. */
  @Override
  public void teleopInit() {
    m_frontleftMotor.setNeutralMode(NeutralMode.Coast);
    m_frontrightMotor.setNeutralMode(NeutralMode.Coast);
    m_backleftMotor.setNeutralMode(NeutralMode.Coast);
    m_backrightMotor.setNeutralMode(NeutralMode.Coast);
  }

  /** This function is called periodically during operator control. */
  @Override
  public void teleopPeriodic() {
    setDriveMoters(-m_driverController.getLeftY(), -m_driverController.getRightX());
  }

  public void setDriveMoters(double forward, double turn) {
    SmartDashboard.putNumber("forward", forward);
    SmartDashboard.putNumber("turn", turn);
  double left = forward - turn;
  double right = forward + turn;

  SmartDashboard.putNumber("left", left);
  SmartDashboard.putNumber("right", right);
  m_frontleftMotor.set(left);
  m_backleftMotor.set(left);
  m_frontrightMotor.set(right);
  m_backrightMotor.set(right);
  }

}